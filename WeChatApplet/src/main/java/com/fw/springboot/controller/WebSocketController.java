package com.fw.springboot.controller;


import com.fw.springboot.WS.WebSocket;
import com.fw.springboot.WS.pojo.Message;
import com.fw.springboot.common.vo.Result;
import com.fw.springboot.service.ChatMessageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin
@Slf4j
@RequestMapping("/webSocket")
public class WebSocketController {

    @Autowired
    WebSocket webSocket;

    @Autowired
    ChatMessageService chatMessageService;

    @GetMapping("/getDoctor")
    public Result<?> getDoctor(){
        HashMap<String, String> stringStringHashMap = new HashMap<>();
        WebSocket doctor = webSocket.getDoctor();
        if (doctor == null){
            return Result.fail("null");
        }
        stringStringHashMap.put("userId",doctor.getUserId());
        stringStringHashMap.put("username", doctor.getUsername());
        return Result.success(stringStringHashMap);
    }

    @GetMapping("/getDoctorList")
    public Result<?> getDoctorList(){
        List<WebSocket> doctorList = webSocket.getDoctorList();
        log.info("doctorList:{}",doctorList);
        return Result.success(doctorList);
    }

    @GetMapping("/getSessionRecording")
    public Result<?> getSessionRecording(@RequestParam("userId")String userId){
        List<Message> sessionRecording = chatMessageService.getSessionRecording(userId);
        log.info("sessionRecording:{}",sessionRecording);
        return Result.success(sessionRecording);
    }
    @GetMapping("/getHistoryMessage")
    public Result<?> getHistoryMessage(@RequestParam("MyId")String MyId ,@RequestParam("otherId")String otherId){
        List<Message> historyMessage = chatMessageService.getHistoryMessage(MyId, otherId);
        return Result.success(historyMessage);
    }

    @Value("${upload.path}") // 读取配置文件中的图片保存路径
    private String uploadPath;


    @Value("${server.port}")//端口号
    private String port;

    @Value("${server.PublicAddress}")//ip
    private String address;

    @PostMapping("/upload")
    public String  uploadImage(@RequestParam("file")MultipartFile file){
        if (file.isEmpty()){
            return "请选择要上传的文件";
        }
        try {
            // 生成唯一文件名
            String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            File saveFile = new File(uploadPath + "/" + fileName);
            file.transferTo(saveFile);
            //返回图片的url
            String imageUrl = "http://" + address  + "/uploadImage/" + fileName;
            return imageUrl;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

    }

    @PostMapping("/photoUpload")
    public String photoUpload(@RequestParam("file")MultipartFile file){
        if (file.isEmpty()){
            return "选择相机拍照的图片";
        }
        try {
            // 生成唯一文件名
            String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            File saveFile = new File(uploadPath + "/" + fileName);
            file.transferTo(saveFile);
            //返回图片的url
            String imageUrl = "http://" + address + "/uploadImage/" + fileName;
            return imageUrl;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
