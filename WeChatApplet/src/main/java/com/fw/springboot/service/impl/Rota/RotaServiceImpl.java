package com.fw.springboot.service.impl.Rota;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fw.springboot.mapper.ReservationMapper;
import com.fw.springboot.mapper.RotaMapper;
import com.fw.springboot.pojo.Reservation.Reservation;
import com.fw.springboot.pojo.Rota.Rota;
import com.fw.springboot.service.ReservationService;
import com.fw.springboot.service.RotaService;
import com.fw.springboot.utils.Base64ToFileConverter;
import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RotaServiceImpl extends ServiceImpl<RotaMapper, Rota> implements RotaService {

    @Autowired
    RotaMapper rotaMapper;

    @Autowired
    Base64ToFileConverter base64ToFileConverter;

    @Value("${server.port}")//端口
    private String port;

    @Value("${server.PublicAddress}")//ip
    private String address;

    @Override
    public int updateRota(String rota) {
        Gson gson = new Gson();
        Rota resultRota = gson.fromJson(rota, Rota.class);
        Integer id = resultRota.getId();
        String name = resultRota.getName();
        String vocationalskill = resultRota.getVocationalskill();
        String workdate = resultRota.getWorkdate();
        String photo = resultRota.getPhoto();
        String fileName = base64ToFileConverter.convertBase64ToFile(photo);
        String imageUrl = "http://" + address  + "/uploadImage/" + fileName + ".jpg";

        int i = rotaMapper.updateProductById(id, name, vocationalskill, imageUrl, workdate);
        return i;
    }

    @Override
    public int updateRotaWithoutPhoto(String rota) {
        Gson gson = new Gson();
        Rota resultRota = gson.fromJson(rota, Rota.class);
        Integer id = resultRota.getId();
        String name = resultRota.getName();
        String vocationalskill = resultRota.getVocationalskill();
        String workdate = resultRota.getWorkdate();

        int i = rotaMapper.updateRotaWithoutPhotoById(id, name, vocationalskill, workdate);
        return i;
    }

    @Override
    public int insertRota(String rota) {
        Gson gson = new Gson();
        Rota resultRota = gson.fromJson(rota, Rota.class);
        String name = resultRota.getName();
        String vocationalskill = resultRota.getVocationalskill();
        String photo = resultRota.getPhoto();
        String workdate = resultRota.getWorkdate();

        String fileName = base64ToFileConverter.convertBase64ToFile(photo);
        String imageUrl = "http://" + address + "/uploadImage/" + fileName + ".jpg";
        int i = rotaMapper.insertRota(null, name, vocationalskill, imageUrl, workdate);
        return i;
    }
}
