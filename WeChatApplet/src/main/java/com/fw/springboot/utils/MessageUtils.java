package com.fw.springboot.utils;

import com.alibaba.fastjson2.JSON;
import com.fw.springboot.WS.pojo.Message;
import com.fw.springboot.WS.pojo.ResultMessage;

import java.util.Date;

/**
 * @version v1.0
 * @ClassName: MessageUtils
 * @Description: 封装json格式消息的工具类
 * @Author:
 */
public class MessageUtils {


        public static String getMessage(boolean isSystemMessage, String fromName, String fromeId, String toId, Object message, Date sendDate) {

        Message result = new Message();
        result.setSystem(isSystemMessage);
        result.setMessage(message);
        result.setFromId(fromeId);
        result.setToId(toId);
        result.setSendDate(sendDate);
        result.setFromName(fromName);
        return JSON.toJSONString(result);
    }
}
