package com.fw.springboot.WS.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @version v1.0
 * @ClassName: Message
 * @Description: 用于封装浏览器发送给服务端的消息数据
 * @Author:
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("chat_message")
public class Message {
    private boolean isSystem;
    private Object message;
    private String fromName;
    private String fromId;
    private String toId;
    private String toName;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date sendDate;
    private String fromAvatar;
    private String toAvatar;

}