package com.fw.springboot.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.fw.springboot.WS.pojo.Message;
import com.fw.springboot.pojo.HealthPopularization.HealthPopularization;

import java.util.List;

public interface HealthPopularizationService extends IService<HealthPopularization> {
    int updateHealthPopularization(String healthPopularization);
    int updateWithoutPicture(String healthPopularization);
    int addHealthPopularization(String healthPopularization);
}
