package com.fw.springboot.service.impl.ChatMessage;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fw.springboot.WS.pojo.Message;
import com.fw.springboot.mapper.ChatMessageMapper;
import com.fw.springboot.service.ChatMessageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@Slf4j
public class ChatMessageServiceImpl extends ServiceImpl<ChatMessageMapper, Message> implements ChatMessageService {

    @Autowired
    ChatMessageMapper chatMessageMapper;

    @Override
    public List<Message> getSessionRecording(String id) {
        List<Message> sessionRecording = chatMessageMapper.getSessionRecording(id);
        return sessionRecording;
    }

    @Override
    public List<Message> getHistoryMessage(String MyId, String otherId) {
        List<Message> historyMessage = chatMessageMapper.getHistoryMessage(MyId, otherId);
        return historyMessage;
    }

    @Override
    public int insertMessage(String toid, String fromid, String toname, String fromname, Integer issystem, Object message, Date senddate) {
        int i = chatMessageMapper.insertMessage(toid, fromid, toname, fromname, issystem, message, senddate);
        return i;
    }
}
