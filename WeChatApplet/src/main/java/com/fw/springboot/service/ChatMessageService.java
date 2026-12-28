package com.fw.springboot.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.fw.springboot.WS.pojo.Message;
import org.apache.ibatis.annotations.Insert;

import java.util.Date;
import java.util.List;

public interface ChatMessageService extends IService<Message> {
    List<Message> getSessionRecording(String id);
    List<Message> getHistoryMessage(String MyId,String otherId);
    int insertMessage(String toid, String fromid, String toname, String fromname, Integer issystem,Object message, Date senddate);
}
