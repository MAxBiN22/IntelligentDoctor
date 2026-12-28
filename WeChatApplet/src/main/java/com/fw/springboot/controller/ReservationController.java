package com.fw.springboot.controller;


import com.fw.springboot.common.vo.Result;
import com.fw.springboot.mapper.ReservationMapper;
import com.fw.springboot.pojo.Reservation.Reservation;
import com.fw.springboot.service.ReservationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@Slf4j
@RequestMapping("/reservation")
public class ReservationController {

    @Autowired
    ReservationService reservationService;

    @Autowired
    ReservationMapper reservationMapper;

    @PostMapping("/addReservation")
    public Result<?> addReservation(@RequestBody String reservation){
        int i = reservationService.addReservation(reservation);
        if (i > 0){
            return Result.success("添加成功");
        }
        return Result.fail("添加失败");
    }

    @GetMapping("/getReservationById")
    public Result<?> getReservationById(@RequestParam("userid") String userid){
        List<Reservation> reservations = reservationMapper.getReservationById(userid);
        return Result.success(reservations);
    }

    @GetMapping("/getReservation")
    public Result<?> getReservation(){
        List<Reservation> reservations = reservationMapper.getReservation();
        return Result.success(reservations);
    }

    @PutMapping("/updateState")
    public Result<?> updateState(@RequestBody String reservation){
        int i = reservationService.updateState(reservation);
        if (i > 0){
            return Result.success("更新成功");
        }
        return Result.fail("更新失败");
    }
}
