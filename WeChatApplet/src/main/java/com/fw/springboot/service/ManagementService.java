package com.fw.springboot.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.fw.springboot.pojo.Management.ManagementAdmin;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;

public interface ManagementService extends IService<ManagementAdmin> {
    HashMap<String,Object> login(ManagementAdmin managementAdmin, HttpSession httpSession, HttpServletResponse httpServletResponse);

}
