package com.fw.springboot.WS.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * @version v1.0
 * @ClassName: ResultMessage
 * @Description: 用来封装服务端给浏览器发送的消息数据
 * @Author:
 */
@Data
public class ResultMessage {


    private String fromName;
    private String fromId;
    private Object message;//如果是系统消息是数组
    private String toId;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date sendDate;
}
