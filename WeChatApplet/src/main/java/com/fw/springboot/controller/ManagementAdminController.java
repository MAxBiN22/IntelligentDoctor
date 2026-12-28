package com.fw.springboot.controller;


import com.fw.springboot.common.vo.Result;
import com.fw.springboot.mapper.ManagementAdminMapper;
import com.fw.springboot.pojo.Management.ManagementAdmin;
import com.fw.springboot.service.ManagementService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/Management")
@CrossOrigin
@Slf4j
public class ManagementAdminController {

    @Autowired
    ManagementAdminMapper managementAdminMapper;

    @Autowired
    ManagementService managementService;

    @PostMapping("/login")
    public Result<?> login(@RequestBody ManagementAdmin managementAdmin, HttpSession httpSession, HttpServletResponse httpServletResponse){
        HashMap<String, Object> data = managementService.login(managementAdmin, httpSession,httpServletResponse);
        if (data != null){
            return Result.success(data);
        }
        return Result.fail("登陆失败");
    }

    @PostMapping("/logout")
    public Result<Map<String,Object>> logout(@RequestHeader("X-Token")String token){
        log.info("X-Token:{}",token);
        //暂未处理
        return Result.success("注销成功");
    }


}
