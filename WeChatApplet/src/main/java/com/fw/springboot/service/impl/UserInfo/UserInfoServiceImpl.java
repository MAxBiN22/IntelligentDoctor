package com.fw.springboot.service.impl.UserInfo;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fw.springboot.mapper.UserInfoMapper;
import com.fw.springboot.pojo.UserInfo.UserInfo;
import com.fw.springboot.pojo.wechatModel.WeChatSessionModel;
import com.fw.springboot.service.PersonalDataService;
import com.fw.springboot.service.UserInfoService;
import com.fw.springboot.utils.Base64ToFileConverter;
import com.fw.springboot.utils.JWTUtils;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
@Slf4j
public class UserInfoServiceImpl extends ServiceImpl<UserInfoMapper, UserInfo> implements UserInfoService {


    @Autowired
    private UserInfoMapper userInfoMapper;

    @Value("${APPID}")
    private String appid;

    @Value("${APPSECRET}")
    private String appsecret;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private Base64ToFileConverter base64ToFileConverter;

    //个人资料
    @Autowired
    private PersonalDataService personalDataService;

    @Value("${server.port}")//端口
    private String port;

    @Value("${server.PublicAddress}")//ip
    private String address;

    // 用于存储用户信息和token
    Map<String,Object> map = new HashMap<>();

    /**
     * 登录验证
     * @param code 临时登录码
     * @return ·
     */

    @Override
    public Map<String, Object> checkLogin(String code) {
        // 根据传入code，调用微信服务器，获取唯一openid
        // 微信服务器接口地址
        String url = "https://api.weixin.qq.com/sns/jscode2session?appid="+appid+ "&secret="+appsecret
                +"&js_code="+ code +"&grant_type=authorization_code";
        String errmsg = "";
        String errcode = "";
        String session_key = "";
        String openid = "";
        WeChatSessionModel weChatSessionModel;
        // 发送请求
        ResponseEntity<String> responseEntity = restTemplate.exchange(url, HttpMethod.GET, null, String.class);
        // 判断请求是否成功
        if(responseEntity != null && responseEntity.getStatusCode() == HttpStatus.OK) {
            // 获取主要内容
            String sessionData = responseEntity.getBody();
            Gson gson = new Gson();
            //将json字符串转化为实体类;
            weChatSessionModel = gson.fromJson(sessionData, WeChatSessionModel.class);
            log.info("返回的数据==>{}",weChatSessionModel);
            //获取用户的唯一标识openid
            openid = weChatSessionModel.getOpenid();
            //获取会话秘钥（具有时效性，用户登录的临时通行证）
            //登录后前端的每次接口请求都需带上session_key
            session_key = weChatSessionModel.getSession_key();
            //获取错误码
            errcode = weChatSessionModel.getErrcode();
            //获取错误信息
            errmsg = weChatSessionModel.getErrmsg();
        }else{
            log.info("出现错误，错误信息：{}",errmsg );
            map.put("errmsg",errmsg);
            return map;
        }
        // 判断是否成功获取到openid
        if ("".equals(openid) || openid == null){
            log.info("错误获取openid,错误信息:{}",errmsg);
            map.put("errmsg",errmsg);
            return map;
        }else{
            // 判断用户是否存在，查询数据库
            LambdaQueryWrapper<UserInfo> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(UserInfo::getOpenid, openid);
            UserInfo userInfo = userInfoMapper.selectOne(queryWrapper);
            // 不存在，加入数据表
            if (userInfo == null){
                //生成userid
                String userid = UUID.randomUUID().toString();
                // 填充初始信息
                UserInfo tempUserInfo = new UserInfo(userid,openid,"微信用户", LocalDateTime.now(),"default.jpg");
                // 加入数据表
                userInfoMapper.insert(tempUserInfo);
                // 加入map返回
                map.put("user",tempUserInfo);
                // 调用自定义类封装的方法，创建token
                String token = JWTUtils.createToken(tempUserInfo.getId().toString());
                map.put("token",token);

                //注册时初始化个人资料
                int i = personalDataService.initializeData(userid);
                return map;
            }else{
                // 存在，将用户信息加入map返回
                map.put("user",userInfo);
                String token = JWTUtils.createToken(userInfo.getId().toString());
                map.put("token",token);
                return map;
            }
        }
    }


    @Override
    public Map<String, Object> updateAvatarUsername(String userInfo) {
        Gson gson = new Gson();
        UserInfo uUserInfo = gson.fromJson(userInfo, UserInfo.class);
        String avatarBase64 = uUserInfo.getAvatar();
        //因为前端获取的头像路径为临时路径，所以要保存在服务器中
        //在前端将avatar转换为了base64

        String fileName = base64ToFileConverter.convertBase64ToFile(avatarBase64);
        String imageUrl = "http://" + address + "/uploadImage/" + fileName + ".jpg";

        String id = uUserInfo.getId();
        String username = uUserInfo.getUsername();
        //修改用户数据中的username和avatar
        userInfoMapper.updateAvatarUsername(id,username,imageUrl);
        //重新获取用户数据
        UserInfo userInfo1 = userInfoMapper.selectById(id);
        log.info("查询的用户数据",userInfo1);
        map.put("user",userInfo1);
        return map;
    }

    public UserInfo getUserById(String userId){
        UserInfo byId = this.getById(userId);
        return byId;
    }

    @Override
    public int updateMemberRole(String updateData) {
        Gson gson = new Gson();
        UserInfo userInfo = gson.fromJson(updateData, UserInfo.class);
        String id = userInfo.getId();
        Integer role = userInfo.getRole();
        int i = userInfoMapper.updateMemberRole(id, role);
        return i;
    }


}
