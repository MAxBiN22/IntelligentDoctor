package com.fw.springboot.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.fw.springboot.pojo.Rota.Rota;

import java.util.List;

public interface RotaService extends IService<Rota> {
    int updateRota(String rota);
    int updateRotaWithoutPhoto(String rota);
    int insertRota(String rota);
}
