package com.fw.springboot.service.impl.HealthPopularization;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fw.springboot.WS.pojo.Message;
import com.fw.springboot.mapper.ChatMessageMapper;
import com.fw.springboot.mapper.HealthPopularizationMapper;
import com.fw.springboot.pojo.HealthPopularization.HealthPopularization;
import com.fw.springboot.service.ChatMessageService;
import com.fw.springboot.service.HealthPopularizationService;
import com.fw.springboot.utils.Base64ToFileConverter;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
@Slf4j
public class HealthPopularizationServiceImpl extends ServiceImpl<HealthPopularizationMapper, HealthPopularization> implements HealthPopularizationService {

    @Autowired
    HealthPopularizationMapper healthPopularizationMapper;

    @Autowired
    Base64ToFileConverter base64ToFileConverter;

    @Value("${server.port}")//端口
    private String port;

    @Value("${server.PublicAddress}")//ip
    private String address;

    @Override
    public int updateHealthPopularization(String healthPopularization) {
        Gson gson = new Gson();
        HealthPopularization resultData = gson.fromJson(healthPopularization, HealthPopularization.class);
        Integer id = resultData.getId();
        String activityposter = resultData.getActivityposter();
        String activitytitle = resultData.getActivitytitle();
        String content = resultData.getContent();
        Integer isshow = resultData.getIsshow();
        Integer type = resultData.getType();

        String file = base64ToFileConverter.convertBase64ToFile(activityposter);
        String imageUrl = "http://" + address +  "/uploadImage/" + file + ".jpg";

        int i = healthPopularizationMapper.updateHealthPopularization(id, imageUrl, activitytitle, content, isshow, type);
        return i;
    }

    @Override
    public int updateWithoutPicture(String healthPopularization) {
        Gson gson = new Gson();
        HealthPopularization resultData = gson.fromJson(healthPopularization, HealthPopularization.class);
        Integer id = resultData.getId();
        String activitytitle = resultData.getActivitytitle();
        String content = resultData.getContent();
        Integer isshow = resultData.getIsshow();
        Integer type = resultData.getType();

        int i = healthPopularizationMapper.updateWithoutPicture(id, activitytitle, content, isshow, type);
        return i;
    }

    @Override
    public int addHealthPopularization(String healthPopularization) {
        Gson gson = new Gson();
        HealthPopularization resultData = gson.fromJson(healthPopularization, HealthPopularization.class);
        String activityposter = resultData.getActivityposter();
        String activitytitle = resultData.getActivitytitle();
        String content = resultData.getContent();
        Integer isshow = resultData.getIsshow();
        Integer type = resultData.getType();

        String file = base64ToFileConverter.convertBase64ToFile(activityposter);
        String imageUrl = "http://" + address + "/uploadImage/" + file + ".jpg";

        int i = healthPopularizationMapper.addHealthPopularization( imageUrl, activitytitle, content, isshow, type);
        return i;
    }
}
