package com.fw.springboot.service.impl.PersonalData;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fw.springboot.mapper.PersonalDataMapper;
import com.fw.springboot.pojo.PersonalData.PersonalData;
import com.fw.springboot.service.PersonalDataService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@Slf4j
public class PersonalDataServiceImpl extends ServiceImpl<PersonalDataMapper, PersonalData> implements PersonalDataService {



    @Autowired
    PersonalDataMapper personalDataMapper;


    @Override
    public int initializeData(String userid) {
        int i = personalDataMapper.InitializeData(userid);
        return i;
    }

    @Override
    public int setName(String personalData) {
        Gson gson = new Gson();
        PersonalData resultPersonalData = gson.fromJson(personalData, PersonalData.class);
        String userid = resultPersonalData.getUserid();
        String name = resultPersonalData.getName();
        int i = personalDataMapper.setName(userid, name);
        return i;
    }

    @Override
    public int setAge(String personalData) {
        Gson gson = new Gson();
        PersonalData resultPersonalData = gson.fromJson(personalData, PersonalData.class);
        String userid = resultPersonalData.getUserid();
        Integer age = resultPersonalData.getAge();
        int i = personalDataMapper.setAge(userid, age);
        return i;
    }

    @Override
    public int setGender(String personalData) {
        log.info("personalData:{}",personalData);
        Gson gson = new Gson();
        PersonalData resultPersonalData = gson.fromJson(personalData, PersonalData.class);
        String userid = resultPersonalData.getUserid();
        Integer gender = resultPersonalData.getGender();
        int i = personalDataMapper.setGender(userid, gender);
        return i;
    }

    @Override
    public int setBirthDate(String personalData) {
        Gson gson = new Gson();
        PersonalData resultPersonalData = gson.fromJson(personalData, PersonalData.class);
        String userid = resultPersonalData.getUserid();
        Date birthdate = resultPersonalData.getBirthdate();
        int i = personalDataMapper.setBirthDate(userid, birthdate);
        return i;
    }
}
