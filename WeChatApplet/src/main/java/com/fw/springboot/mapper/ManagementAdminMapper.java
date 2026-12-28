package com.fw.springboot.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fw.springboot.pojo.Management.ManagementAdmin;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ManagementAdminMapper extends BaseMapper<ManagementAdmin> {
}
