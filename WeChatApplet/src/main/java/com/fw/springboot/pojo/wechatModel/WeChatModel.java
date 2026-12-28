package com.fw.springboot.pojo.wechatModel;

import lombok.Data;

//接收小程序传入参数

@Data
public class WeChatModel {

    //临时登录凭证
    private String code;

    //微信服务器上的唯一id
    private String openId;
}