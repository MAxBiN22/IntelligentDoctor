package com.fw.springboot;

import com.fw.springboot.mapper.UserInfoMapper;
import com.fw.springboot.pojo.UserInfo.UserInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class SpringbootApplicationTests {


    @Autowired
    UserInfoMapper userInfoMapper;


    @Test
    void contextLoads() {
    }

    @Test
    void userInfoMapper(){
        UserInfo userById = userInfoMapper.getUserById("68b89714-f2a4-48f3-a207-82f94316d6b3");
        System.out.println(userById);
    }

}
