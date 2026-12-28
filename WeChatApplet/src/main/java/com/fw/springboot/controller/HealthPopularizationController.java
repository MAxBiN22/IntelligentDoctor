package com.fw.springboot.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fw.springboot.common.vo.Result;
import com.fw.springboot.mapper.HealthPopularizationMapper;
import com.fw.springboot.pojo.HealthPopularization.HealthPopularization;
import com.fw.springboot.service.HealthPopularizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/HealthPopularization")
public class HealthPopularizationController {

    @Autowired
    HealthPopularizationService healthPopularizationService;

    @Autowired
    HealthPopularizationMapper healthPopularizationMapper;


    @GetMapping("/getHealthPopularizationShow")//获取显示在主页的健康科普，且仅获取id,标题,图片,更新时间
    public Result<?> getHealthPopularizationShow(){
        List<HealthPopularization> healthPopularizationShow = healthPopularizationMapper.getHealthPopularizationShow();
        return Result.success(healthPopularizationShow);
    }

    @GetMapping("getHealthPopularizationById")
    public Result<?> getHealthPopularizationById(@RequestParam("id")Integer id){
        HealthPopularization healthPopularizationById = healthPopularizationMapper.getHealthPopularizationById(id);
        return Result.success(healthPopularizationById);
    }

    @GetMapping("/getHealthPopularization")
    public Result<?> getHealthPopularization(){
//        QueryWrapper<HealthPopularization> healthPopularizationQueryWrapper = new QueryWrapper<>();
//        List<HealthPopularization> healthPopularizations = healthPopularizationMapper.selectList(healthPopularizationQueryWrapper);
        List<HealthPopularization> healthPopularizations = healthPopularizationMapper.getHealthPopularization();
        return Result.success(healthPopularizations);
    }

    @PutMapping("/updateHealthPopularization")
    public Result<?> updateHealthPopularization(@RequestBody String healthPopularization){
        int i = healthPopularizationService.updateHealthPopularization(healthPopularization);
        if(i > 0){
            return Result.success("更新成功");
        }
        return Result.success("更新失败");
    }

    @PutMapping("/updateWithoutPicture")
    public Result<?> updateWithoutPicture(@RequestBody String healthPopularization){
        int i = healthPopularizationService.updateWithoutPicture(healthPopularization);
        if(i > 0){
            return Result.success("更新成功");
        }
        return Result.success("更新失败");
    }

    @DeleteMapping("/deleteHealthPopularization")
    public Result<?> deleteHealthPopularization(@RequestHeader("id") Integer id){
        int i = healthPopularizationMapper.deleteHealthPopularization(id);
        if(i > 0){
            return Result.success("删除成功");
        }
        return Result.success("删除失败");
    }

    @PostMapping("/addHealthPopularization")
    public Result<?> addHealthPopularization(@RequestBody String healthPopularization){
        int i = healthPopularizationService.addHealthPopularization(healthPopularization);
        if(i > 0){
            return Result.success("添加成功");
        }
        return Result.success("添加失败");
    }
}
