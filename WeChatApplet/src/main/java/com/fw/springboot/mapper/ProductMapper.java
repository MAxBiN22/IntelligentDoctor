package com.fw.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fw.springboot.pojo.product.Product;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.Date;
import java.util.List;

@Mapper
public interface ProductMapper extends BaseMapper<Product> {
    List<Product> getNameAndStockByTypeName(String typeName);
    List<Product> getAllProduct();
    void updateProductById(Integer productid,String productname,Integer typeid,Integer stock,Float price,String picture,String intro);
    void updateProductByIdWithoutPicture(Integer productid,String productname,Integer typeid,Integer stock,Float price,String intro);
    @Delete("delete from product where productid = #{id}")
    int deleteById(Integer id);
    @Delete("delete from product where typeID = #{id}")
    int deleteByTypeid(Integer id);
    int insertProduct(Integer productid, String productname, Integer typeid, Integer stock, Float price, String picture, String intro, Date date);
    @Select("select * from product where typeid = #{typeid}")
    List<Product> getProductByType(Long typeid);
}
