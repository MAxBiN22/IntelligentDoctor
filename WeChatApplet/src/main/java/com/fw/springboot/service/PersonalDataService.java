package com.fw.springboot.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.fw.springboot.pojo.PersonalData.PersonalData;

public interface PersonalDataService extends IService<PersonalData> {
    int initializeData(String userid);
    int setName(String personalData);
    int setAge(String personalData);
    int setGender(String personalData);
    int setBirthDate(String personalData);
}
