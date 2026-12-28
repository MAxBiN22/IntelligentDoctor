package com.fw.springboot.pojo.HealthPopularization;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("healthPopularization")
public class HealthPopularization {
    private Integer id;
    private String activityposter;
    private String activitytitle;
    private String content;
    private Date createdate;
    private Date updatedate;
    private Integer isshow;//默认为0(不显示)1(显示)
    private Integer type;
}
