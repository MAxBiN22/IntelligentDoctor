package com.fw.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fw.springboot.WS.pojo.Message;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.List;

@Mapper
public interface ChatMessageMapper extends BaseMapper<Message> {
    List<Message> getSessionRecording(String id);
    List<Message> getHistoryMessage(String MyId,String otherId);
    @Insert("insert into chat_message values(null,#{issystem},#{message},#{fromname},#{fromid},#{toid},#{toname},#{senddate})")
    int insertMessage(String toid, String fromid, String toname, String fromname, Integer issystem,Object message, Date senddate);
}
