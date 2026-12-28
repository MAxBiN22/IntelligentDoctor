package com.fw.springboot.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.fw.springboot.pojo.product.Product;

import java.util.List;

public interface ProductService extends IService<Product> {
    List<Product> getNameAndStockByTypeName(String typeName);
    List<Product> getAllProduct();
    void updateProduct(String product);
    void updateProductWithoutPicture(String product);
    int deleteById(Integer id);
    int insertProduct(String product);
}
