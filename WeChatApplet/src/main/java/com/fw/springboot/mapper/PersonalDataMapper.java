package com.fw.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fw.springboot.pojo.PersonalData.PersonalData;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.Date;

@Mapper
public interface PersonalDataMapper extends BaseMapper<PersonalData> {
    @Insert("insert into personaldata values(null,#{userid},null,null,null,null)")
    int InitializeData(String userid);
    @Select("select * from personaldata where userid = #{userid}")
    PersonalData selectPersonalDataByuserId(String userid);
    @Update("update personaldata set name = #{name} where userid = #{userid}")
    int setName(String userid,String name);
    @Update("update personaldata set age = #{age} where userid = #{userid}")
    int setAge(String userid,Integer age);
    @Update("update personaldata set gender = #{gender} where userid = #{userid}")
    int setGender(String userid,Integer gender);
    @Update("update personaldata set birthDate = #{birthDate} where userid = #{userid}")
    int setBirthDate(String userid, Date birthDate);
}
