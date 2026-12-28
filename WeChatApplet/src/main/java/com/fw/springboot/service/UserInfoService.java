package com.fw.springboot.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.fw.springboot.pojo.UserInfo.UserInfo;

import java.util.Map;

public interface UserInfoService extends IService<UserInfo> {
    Map<String,Object> checkLogin(String code);
    Map<String, Object> updateAvatarUsername(String userInfo);
    UserInfo getUserById(String userId);
    int updateMemberRole(String updateData);
}
