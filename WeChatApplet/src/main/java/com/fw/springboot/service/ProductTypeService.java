package com.fw.springboot.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.fw.springboot.pojo.product.ProductType;

import java.util.List;

public interface ProductTypeService extends IService<ProductType> {
    int updateType(String productType);
    int deleteTypeById(Integer productTypeId);
    int insertType(String productType);
}
