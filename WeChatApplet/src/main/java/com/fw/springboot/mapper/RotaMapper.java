package com.fw.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fw.springboot.pojo.Rota.Rota;
import com.fw.springboot.pojo.UserInfo.UserInfo;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RotaMapper extends BaseMapper<Rota> {
    @Select("select * from rota")
    List<Rota> getRota();
    @Update("update rota set name = #{name},vocationalSkill = #{vocationalSkill},photo = #{photo},workDate = #{workDate} where id = #{id}")
    int updateProductById(Integer id,String name,String vocationalSkill,String photo,String workDate);
    @Update("update rota set name = #{name},vocationalSkill = #{vocationalSkill},workDate = #{workDate} where id = #{id}")
    int updateRotaWithoutPhotoById(Integer id,String name,String vocationalSkill,String workDate);
    @Delete("delete from rota where id = #{id}")
    int deleteRotaById(Integer id);
    @Insert("insert into rota values (#{id},#{name},#{vocationalskill},#{photo},#{workdate})")
    int insertRota(Integer id,String name,String vocationalskill,String photo,String workdate);
}
