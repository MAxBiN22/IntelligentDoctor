package com.fw.springboot.pojo.UserInfo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("wx_user")
public class UserInfo {
    //ID
    @TableId
    private String id;
    //微信唯一标识
    private String openid;
    //昵称
    private String username;
    //注册时间
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createtime;
    // 头像
    private String avatar;
    //用户类型
    private Integer role;

    public UserInfo(String id, String openid, String username, LocalDateTime createtime, String avatar) {
        this.id = id;
        this.openid = openid;
        this.username = username;
        this.createtime = createtime;
        this.avatar = avatar;
    }
}