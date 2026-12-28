package com.fw.springboot.service.impl.Management;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fw.springboot.mapper.ManagementAdminMapper;
import com.fw.springboot.pojo.Management.ManagementAdmin;
import com.fw.springboot.service.ManagementService;
import com.fw.springboot.utils.JWTUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.UUID;

@Service
@Slf4j
public class ManagementServiceImpl extends ServiceImpl<ManagementAdminMapper, ManagementAdmin> implements ManagementService {


    @Override
    public HashMap<String, Object> login(ManagementAdmin managementAdmin, HttpSession httpSession, HttpServletResponse response) {
        log.info("managementAdmin:{}",managementAdmin);
        LambdaQueryWrapper<ManagementAdmin> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ManagementAdmin::getUsername,managementAdmin.getUsername());
        wrapper.eq(ManagementAdmin::getPassword,managementAdmin.getPassword());
        ManagementAdmin loginAdmin = this.getOne(wrapper);
        if (loginAdmin != null){
            httpSession.setAttribute("User",loginAdmin.getUsername());
            String key = "user::" + UUID.randomUUID();
            HashMap<String, Object> data = new HashMap<>();
            data.put(JWTUtils.header,JWTUtils.createToken(loginAdmin.getUsername()));
            data.put("token",key);
            return data;
        }

        return null;
    }
}
