package com.fw.springboot.WS;


import com.alibaba.fastjson2.JSON;
import com.fw.springboot.WS.pojo.Message;
import com.fw.springboot.pojo.UserInfo.UserInfo;
import com.fw.springboot.service.ChatMessageService;
import com.fw.springboot.service.UserInfoService;
import com.fw.springboot.utils.MessageUtils;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.websocket.*;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

@Slf4j
@ServerEndpoint(value = "/webSocket/{userId}")
@Component
public class WebSocket {


    private Session session;
    private String userId;
    private Integer role;
    private String username;

    public Session getSession() {
        return session;
    }

    public String getUserId() {
        return userId;
    }

    public Integer getRole() {
        return role;
    }

    public String getUsername() {
        return username;
    }

    @Override
    public String toString() {
        return "WebSocket{" +
                "session=" + session +
                ", userId='" + userId + '\'' +
                ", role=" + role +
                ", username='" + username + '\'' +
                '}';
    }

    private static CopyOnWriteArrayList<WebSocket> webSocketSet = new CopyOnWriteArrayList<>();

    //新建list集合存储数据
    private static List<Message> messageList = new ArrayList<>();

    //设置一次性存储数据的list的长度为固定值，每当list的长度达到固定值时，向数据库存储一次
    private static final Integer LIST_SIZE = 5;




    public static ChatMessageService chatMessageService;

    @Autowired
    public void setChatMessageService(ChatMessageService chatMessageService){
        WebSocket.chatMessageService = chatMessageService;
    }

    public static UserInfoService userInfoService;

    @Autowired
    public void setUserInfoService(UserInfoService userInfoService){
        WebSocket.userInfoService = userInfoService;
    }

    /**
     * 建立websocket连接后，被调用
     * @param session
     */
    @OnOpen
    public void onOpen(Session session, @PathParam("userId")String userId) throws IOException {
        //防止用户重复登陆
        for (WebSocket webSocket :webSocketSet) {
            if (webSocket.getUserId().equals(userId)){
                log.info("重复登陆");
                return;
            }
        }
        UserInfo userById = userInfoService.getUserById(userId);
        this.session = session;
        this.userId = userId;
        this.role = userById.getRole();
        this.username = userById.getUsername();
        webSocketSet.add(this);
        log.info("【webSocket信息】有新的连接，总数:{}",webSocketSet.size());
        log.info("【webSocket信息】WebSocket:{}",this.toString());
        //登陆成功时，发送全体消息，自己已上线
        for (WebSocket webSocket :webSocketSet) {
            String message = MessageUtils.getMessage(true, this.username, this.userId, null, getMemberId(), new Date());
            webSocket.getSession().getBasicRemote().sendText(message);
        }

    }

    public List<String> getMemberId(){
        List<String> strings = new ArrayList<>();
        for (WebSocket webSocket :webSocketSet) {
            strings.add(webSocket.getUserId());
        }
        return strings;
    }


    /**
     * 浏览器发送消息到服务端，该方法被调用
     *
     * 张三  -->  李四
     * @param message
     */
    @OnMessage
    public void onMessage(String message) throws IOException {
//        log.info("【webSocket信息】收到客户端发来的信息:{}",message);
        Gson gson = new Gson();
        Message receiveMessage = gson.fromJson(message, Message.class);

        if (receiveMessage.isSystem()){//判断是否为系统消息
            if (receiveMessage.getMessage().equals("updatePharmacyData")){//判断是否为更新商品库消息广播
                //群发给所有在线用户
                for (WebSocket webSocket :webSocketSet) {
                    log.info("updatePharmacyData");
                    webSocket.getSession().getBasicRemote().sendText(message);
                }
                return;
            }else if (receiveMessage.getMessage().equals("updateHealthPopularization")){//判断是否为更新健康科普消息广播
                //群发给所有在线用户
                for (WebSocket webSocket :webSocketSet) {
                    log.info("updateHealthPopularization");
                    webSocket.getSession().getBasicRemote().sendText(message);
                }
                return;
            }else if (receiveMessage.getMessage().equals("updateRota")){//判断是否为更新健康科普消息广播
                //群发给所有在线用户
                for (WebSocket webSocket :webSocketSet) {
                    log.info("updateRota");
                    webSocket.getSession().getBasicRemote().sendText(message);
                }
                return;
            }else if (receiveMessage.getMessage().equals("updateReservation")){//判断是否为更新健康科普消息广播
                //群发给所有在线用户
                for (WebSocket webSocket :webSocketSet) {
                    log.info("updateReservation");
                    webSocket.getSession().getBasicRemote().sendText(message);
                }
                return;
            }else if (receiveMessage.getMessage().equals("updateMemberRole") && receiveMessage.getToId() != ""){//判断是否为更新健康科普消息广播
                //根据toId获取要发送对象的session
                for (WebSocket webSocket :webSocketSet) {
                    if (webSocket.getUserId().equals(receiveMessage.getToId())){
                        log.info("updateMemberRole");
                        webSocket.getSession().getBasicRemote().sendText(message);
                    }
                }
                return;
            }
        }

        String toId = receiveMessage.getToId();
        //根据toId获取要发送对象的session
        for (WebSocket webSocket :webSocketSet) {
            if (webSocket.getUserId().equals(toId)){
                webSocket.getSession().getBasicRemote().sendText(message);
//                每发送五次信息进行一次数据存储
//                messageList.add(receiveMessage);
//                if (messageList.size() == LIST_SIZE){
//                    chatMessageService.saveBatch(messageList);
//                    messageList.clear();
//                }
//                不过前端可能会出现消息接收出错事件，所以暂时使用发送一次消息存储一次
                String toId1 = receiveMessage.getToId();
                String fromId = receiveMessage.getFromId();
                String toName = receiveMessage.getToName();
                String fromName = receiveMessage.getFromName();
                Object message1 = receiveMessage.getMessage();
                Date sendDate = receiveMessage.getSendDate();
                Integer isSystem = receiveMessage.isSystem()?1:0;
                chatMessageService.insertMessage(toId1,fromId,toName,fromName,isSystem,message1,sendDate);
//                chatMessageService.save(receiveMessage);

            }
        }

    }

    /**
     * 断开 websocket 连接时被调用
     * @param session
     */
    @OnClose
    public void onClose(Session session) throws IOException {
        webSocketSet.remove(this);
        log.info("【webSocket信息】连接断开，总数:{}",webSocketSet.size());
        //存储消息记录
        if (messageList.size() > 0){
            chatMessageService.saveBatch(messageList);
            messageList.clear();
        }
        //退出时再告知全体用户，自己已下线
        for (WebSocket webSocket :webSocketSet) {
            String message = MessageUtils.getMessage(true, this.username, this.userId, null, getMemberId(), new Date());
            webSocket.getSession().getBasicRemote().sendText(message);
        }
    }


    public static WebSocket getDoctor(){
        for (WebSocket webSocket :webSocketSet) {
            if (webSocket.role == 2){
                return webSocket;
            }
        }
        return null;
    }

    public static List<WebSocket> getDoctorList(){
        List<WebSocket> webSockets = new ArrayList<>();
        for (WebSocket webSocket :webSocketSet) {
            if (webSocket.role == 2){
                webSockets.add(webSocket);
            }
        }
        return webSockets;
    }
}
