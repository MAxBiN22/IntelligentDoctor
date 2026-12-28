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
@TableName("producttype")
public class ProductType {
    private Integer typeid;
    private String typename;
    private LocalDateTime createtime;
    private LocalDateTime updatetime;

}
