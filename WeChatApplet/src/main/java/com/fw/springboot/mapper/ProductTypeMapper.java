package com.fw.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fw.springboot.pojo.product.ProductType;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.Date;
import java.util.List;

@Mapper
public interface ProductTypeMapper extends BaseMapper<ProductType> {
    @Update("update producttype set typename = #{typename} where typeid = #{typeid}")
    int updateType(Integer typeid,String typename);
    @Delete("delete from producttype where typeid = #{productTypeId}")
    int deleteTypeById(Integer productTypeId);
    int insertType(Integer typeid, String typename, Date date);
}
