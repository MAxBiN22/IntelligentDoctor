package com.fw.springboot.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fw.springboot.common.vo.Result;
import com.fw.springboot.mapper.ProductMapper;
import com.fw.springboot.pojo.product.Product;
import com.fw.springboot.pojo.product.ProductType;
import com.fw.springboot.service.ProductService;
import com.fw.springboot.service.ProductTypeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@Slf4j
@RequestMapping("/product")
public class ProductController {

    @Autowired
    ProductService productService;

    @Autowired
    ProductTypeService productTypeService;


    @Autowired
    ProductMapper productMapper;

    //获取所有商品类型
    @GetMapping("/getProductType")
    public Result<?> getProductType(){
        QueryWrapper<ProductType> productTypeQueryWrapper = new QueryWrapper<>();
        List<ProductType> productType = productTypeService.getBaseMapper().selectList(productTypeQueryWrapper);
        return Result.success(productType);
    }

    @GetMapping("/getProductTypeProduct")
    public Result<?> getProductTypeProduct(@RequestParam("TypeName") String typeName){
        //根据类型查对应的产品
        List<Product> nameAndStockByTypeName = productService.getNameAndStockByTypeName(typeName);
        return Result.success(nameAndStockByTypeName);
    }
    //获取所有商品与其对应种类名
    @GetMapping("/getAllProductWithType")
    public Result<?> getAllProductWithType(){
        //直接查询所有的产品，同时查询出对应的类型名
        List<Product> allProduct = productService.getAllProduct();
        return Result.success(allProduct);
    }
    //获取所有商品
    @GetMapping("/getAllProduct")
    public Result<?> getAllProduct(){
        QueryWrapper<Product> productQueryWrapper = new QueryWrapper<>();
        List<Product> products = productService.getBaseMapper().selectList(productQueryWrapper);
        return Result.success(products);
    }

    //有修改图片的情况
    @PutMapping("/update")
    public Result<?> upload(@RequestBody String product){
        productService.updateProduct(product);
        return Result.success("更新成功");
    }
    //没有修改图片的情况
    @PutMapping("/updateWithoutPicture")
    public Result<?> uploadWithoutPicture(@RequestBody String product){
        productService.updateProductWithoutPicture(product);
        return Result.success("更新成功");
    }
    @PutMapping("/updateType")
    public Result<?> updateType(@RequestBody String productType){
        int i = productTypeService.updateType(productType);
        if (i > 0){
            return Result.success("更新成功");
        }
        return Result.fail("更新失败");
    }
    //删除商品
    @DeleteMapping("/deleteProductById")
    public Result<?> deleteProductById(@RequestHeader("productid") Integer productid){
        int i = productService.deleteById(productid);
        if (i>0){
            return Result.success("删除成功");
        }
        return Result.fail("删除失败");
    }
    //删除商品类型
    @DeleteMapping("/deleteTypeById")
    public Result<?> deleteTypeById(@RequestHeader("productTypeId")Integer productTypeId){
        int i = productTypeService.deleteTypeById(productTypeId);
        if (i > 0){
            return Result.success("删除成功");
        }
        return Result.fail("删除失败");
    }
    //根据对应typeid删除其底下的所有商品
    @DeleteMapping("/deleteProductByTypeId")
    public Result<?> deleteTypeByTypeId(@RequestHeader("productTypeId")Integer productTypeId){
        log.info("productTypeId:{}",productTypeId);
        int i = productMapper.deleteByTypeid(productTypeId);
        if (i > 0){
            return Result.success("删除成功");
        }
        return Result.fail("删除失败");
    }
    @PostMapping("/insertProduct")
    public Result<?> insertProduct(@RequestBody String product){
        int i = productService.insertProduct(product);
        if (i > 0 ){
            return Result.success("添加成功");
        }
        return  Result.fail("添加失败");
    }
    @PostMapping("/insertType")
    public Result<?> insertType(@RequestBody String productType){
        int i = productTypeService.insertType(productType);
        if (i > 0){
            return Result.success("添加成功");
        }
        return Result.fail("添加成失败");
    }

    @GetMapping("/getProductByType")
    public Result<?> getProductByType(@RequestParam("typeid") Long typeid){
        List<Product> productByType = productMapper.getProductByType(typeid);
        return Result.success(productByType);
    }
}
