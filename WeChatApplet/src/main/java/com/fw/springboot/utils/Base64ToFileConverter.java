package com.fw.springboot.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.UUID;


@Slf4j
@Component
public class Base64ToFileConverter {


    @Value("${upload.path}") // 读取配置文件中的图片保存路径
    private String uploadPath;

    public String convertBase64ToFile(String base64Data) {
        String fileName = UUID.randomUUID().toString();
        try {
            // 解码Base64字符串为字节数组
            byte[] data = Base64.getDecoder().decode(base64Data);
            String filePath = uploadPath + '/' + fileName + ".jpg";
            // 将字节数组写入文件
            FileOutputStream outputStream = new FileOutputStream(filePath);
            outputStream.write(data);
            outputStream.close();
            log.info("filePath:{}",filePath);
            return fileName;
        } catch (IOException e) {
            return e.getMessage();
        }
    }
}