package com.fw.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fw.springboot.pojo.UserInfo.UserInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface UserInfoMapper extends BaseMapper<UserInfo> {
    void updateAvatarUsername(String id,String username,String avatar);

    @Select("select username from wx_user where id = #{id}")
    String selectUsernameById(String id);

//    @Select("select * from wx_user where id = #{userId}")
    UserInfo getUserById(String userId);

    @Select("select * from wx_user where role = 2")
    List<UserInfo> getAllDoctor();

    @Select("select * from wx_user where role != 1")
    List<UserInfo> getMembersWithoutAdmin();

    @Update("update wx_user set role = #{role} where id = #{id}")
    int updateMemberRole(String id,Integer role);
}
