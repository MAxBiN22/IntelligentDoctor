package com.fw.springboot.controller;


import com.fw.springboot.common.vo.Result;
import com.fw.springboot.mapper.UserInfoMapper;
import com.fw.springboot.pojo.UserInfo.UserInfo;
import com.fw.springboot.pojo.wechatModel.WeChatModel;
import com.fw.springboot.service.UserInfoService;
import com.fw.springboot.utils.JWTUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

@RestController
@Slf4j
@CrossOrigin
@RequestMapping("/userInfo")
public class UserInfoController {

    @Autowired
    private UserInfoService userInfoService;

    @Autowired
    private UserInfoMapper userInfoMapper;
    /**
     * 微信登录
     *
     * @param weChatModel 获取临时凭证code
     * @param response    ·
     * @return 返回执行结果
     */
    @PostMapping("/login")
    public Result<Object> loginCheck(@RequestBody WeChatModel weChatModel, HttpServletResponse response) {
        // 登录检查，失败返回的map中只有一个数据（错误信息），成功的返回有两个数据（用户信息和token）
        Map<String, Object> resultMap = userInfoService.checkLogin(weChatModel.getCode());
        log.info("resultMap长度: " + resultMap.size());
        log.info("errmsg: " + resultMap.get("errmsg"));
        // 检查返回的map的长度，判断是否登录操作成功
        if (resultMap.size() > 1) {
            // 登录成功，将用户信息放到响应体返回，将token放到响应头返回
            log.info("创建的token为=>{}", resultMap.get("token"));
            // 将token添加入响应头以及返回用户信息
            response.setHeader(JWTUtils.header, (String) resultMap.get("token"));
            return Result.success(resultMap.get("user"));
        } else {
            // 反之，失败返回错误信息
            return Result.fail(resultMap.get("errmsg").toString());
        }
    }
    @PostMapping("/upLoadAvatarUsername")
    public Result<?> loginLoadAvatarUsername(@RequestBody String userInfo){
        Map<String, Object> map = userInfoService.updateAvatarUsername(userInfo);
        return Result.success(map.get("user"));
    }

    @GetMapping("/getAllDoctor")
    public Result<?> getAllDoctor(){
        List<UserInfo> allDoctor = userInfoMapper.getAllDoctor();
        return Result.success(allDoctor);
    }

    @GetMapping("/getMembersWithoutAdmin")
    public Result<?> getMembersWithoutAdmin(){
        List<UserInfo> membersWithoutAdmin = userInfoMapper.getMembersWithoutAdmin();
        return Result.success(membersWithoutAdmin);
    }

    @PutMapping("/updateMemberRole")
    public Result<?> updateMemberRole(@RequestBody String updateData){
        int i = userInfoService.updateMemberRole(updateData);
        if (i > 0){
            return Result.success("更新成功");
        }
        return Result.fail("更新失败");
    }

}