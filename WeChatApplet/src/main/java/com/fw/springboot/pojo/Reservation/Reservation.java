package com.fw.springboot.pojo.Reservation;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("reservation")
public class Reservation {
    private Integer id;
    private String name;
    private Integer gender;
    private Integer age;
    private String phone;
    private String doctorname;
    private String time;
    private String describe;
    private Integer state;
    private String userid;
    private Date createtime;
    private Date updatetime;
}
