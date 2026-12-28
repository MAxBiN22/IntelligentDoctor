package com.fw.springboot.pojo.product;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductWithType {
    private int productID;
    private String productName;
    private int typeID;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String picture;
    private String intro;
    private Integer stock;
    private Float price;
    private String typeName;
}
