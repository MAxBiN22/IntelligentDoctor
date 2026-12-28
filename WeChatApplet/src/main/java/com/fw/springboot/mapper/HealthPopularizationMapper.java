package com.fw.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fw.springboot.WS.pojo.Message;
import com.fw.springboot.pojo.HealthPopularization.HealthPopularization;
import org.apache.ibatis.annotations.*;

import java.util.Date;
import java.util.List;

@Mapper
public interface HealthPopularizationMapper extends BaseMapper<HealthPopularization> {
    @Select("select id,activityPoster,activityTitle,updateDate from healthpopularization where isShow = 1")
    List<HealthPopularization> getHealthPopularizationShow();
    @Select("select * from healthpopularization")
    List<HealthPopularization> getHealthPopularization();
    @Select("select * from healthpopularization where id = #{id}")
    HealthPopularization getHealthPopularizationById(Integer id);
    @Update("update healthpopularization set activityPoster = #{activityPoster},activityTitle=#{activityTitle},content = #{content},isShow = #{isShow},type = #{type} where id = #{id}")
    int updateHealthPopularization(Integer id, String activityPoster, String activityTitle, String content,Integer isShow,Integer type);

    @Update("update healthpopularization set activityTitle=#{activityTitle},content = #{content},isShow = #{isShow},type = #{type} where id = #{id}")
    int updateWithoutPicture(Integer id, String activityTitle, String content, Integer isShow,Integer type);

    @Delete("delete from healthpopularization where id = #{id}")
    int deleteHealthPopularization(Integer id);

    @Insert("insert into healthpopularization values(null,#{activityPoster},#{activityTitle},#{content},CURRENT_TIMESTAMP,CURRENT_TIMESTAMP,#{isShow},#{type} )")
    int addHealthPopularization(String activityPoster, String activityTitle, String content,Integer isShow,Integer type);
}
