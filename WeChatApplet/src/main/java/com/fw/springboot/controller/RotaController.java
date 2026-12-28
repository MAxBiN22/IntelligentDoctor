package com.fw.springboot.controller;


import com.fw.springboot.common.vo.Result;
import com.fw.springboot.mapper.RotaMapper;
import com.fw.springboot.pojo.Rota.Rota;
import com.fw.springboot.service.RotaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/Rota")
public class RotaController {

    @Autowired
    private RotaMapper rotaMapper;

    @Autowired
    private RotaService rotaService;

    @RequestMapping("/getRota")
    public Result<?> getRota(){
        List<Rota> rota = rotaMapper.getRota();
        return Result.success(rota);
    }

    //有修改图片的情况
    @PutMapping("/update")
    public Result<?> upload(@RequestBody String rota){
        int i = rotaService.updateRota(rota);
        if (i > 0){
            return Result.success("更新成功");
        }
        return Result.fail("更新失败");
    }
    //没有修改图片的情况
    @PutMapping("/updateWithoutPhoto")
    public Result<?> uploadWithoutPicture(@RequestBody String rota){
        int i = rotaService.updateRotaWithoutPhoto(rota);
        if (i > 0){
            return Result.success("更新成功");
        }
        return Result.fail("更新失败");
    }

    @DeleteMapping("/deleteRotaById")
    public Result<?> deleteRotaById(@RequestHeader("id") Integer id){
        int i = rotaMapper.deleteRotaById(id);
        if (i > 0){
            return Result.success("删除成功");
        }
        return Result.fail("删除失败");
    }

    @PostMapping("/insertRota")
    public Result<?> insertRota(@RequestBody String rota){
        int i = rotaService.insertRota(rota);
        if (i > 0){
            return Result.success("新增成功");
        }
        return Result.fail("新增失败");
    }
}
