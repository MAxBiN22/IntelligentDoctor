package com.fw.springboot.controller;


import com.fw.springboot.common.vo.Result;
import com.fw.springboot.mapper.PersonalDataMapper;
import com.fw.springboot.pojo.PersonalData.PersonalData;
import com.fw.springboot.service.PersonalDataService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequestMapping("/personalData")
public class PersonalDataController {

    @Autowired
    PersonalDataService personalDataService;

    @Autowired
    PersonalDataMapper personalDataMapper;

    @GetMapping("getPersonalData")
    public Result<?> getPersonalData(@RequestParam("userid") String userid){
        PersonalData personalData = personalDataMapper.selectPersonalDataByuserId(userid);
        return Result.success(personalData);
    }

    @PutMapping("/setGender")
    public Result<?> setGender(@RequestBody String personalData){
        int i = personalDataService.setGender(personalData);
        if (i > 0){
            return Result.success("设置成功");
        }
        return Result.fail("设置失败");
    }
    @PutMapping("/setName")
    public Result<?> setName(@RequestBody String personalData){
        int i = personalDataService.setName(personalData);
        if (i > 0){
            return Result.success("设置成功");
        }
        return Result.fail("设置失败");
    }
    @PutMapping("/setAge")
    public Result<?> setAge(@RequestBody String personalData){
        int i = personalDataService.setAge(personalData);
        if (i > 0){
            return Result.success("设置成功");
        }
        return Result.fail("设置失败");
    }
    @PutMapping("/setBirthDate")
    public Result<?> setBirthDate(@RequestBody String personalData){
        int i = personalDataService.setBirthDate(personalData);
        if (i > 0){
            return Result.success("设置成功");
        }
        return Result.fail("设置失败");
    }
}
