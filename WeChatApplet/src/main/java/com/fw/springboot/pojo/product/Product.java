package com.fw.springboot.pojo.product;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("product")
public class Product {
    private Integer productid;
    private String productname;
    private Integer typeid;
    private LocalDateTime createtime;
    private LocalDateTime updatetime;
    private String picture;
    private String intro;
    private Integer stock;
    private Float price;

}