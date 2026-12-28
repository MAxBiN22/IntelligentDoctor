package com.fw.springboot.pojo.PersonalData;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("personaldata")
public class PersonalData {
    private Integer id;
    private String userid;
    private String name;
    private Integer age;
    private Integer gender;//1(男性)，0(女性)
    private Date birthdate;
}
