package com.fw.springboot.service.impl.Product;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fw.springboot.mapper.ProductTypeMapper;
import com.fw.springboot.pojo.product.ProductType;
import com.fw.springboot.service.ProductTypeService;
import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductTypeServiceImpl extends ServiceImpl<ProductTypeMapper, ProductType> implements ProductTypeService {

    @Autowired
    ProductTypeMapper productTypeMapper;

    @Override
    public int updateType(String productType) {
        Gson gson = new Gson();
        ProductType resultProductType = gson.fromJson(productType, ProductType.class);
        Integer typeid = resultProductType.getTypeid();
        String typename = resultProductType.getTypename();
        int i = productTypeMapper.updateType(typeid, typename);
        return i;
    }

    @Override
    public int deleteTypeById(Integer productTypeId) {
        int i = productTypeMapper.deleteTypeById(productTypeId);
        return i;
    }

    @Override
    public int insertType(String productType) {
        Gson gson = new Gson();
        ProductType resultproductType = gson.fromJson(productType, ProductType.class);
        String typename = resultproductType.getTypename();
        int insertCount = productTypeMapper.insertType(null, typename,null);
        return insertCount;
    }
}
