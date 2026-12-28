package com.fw.springboot.service.impl.Reservation;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fw.springboot.mapper.ReservationMapper;
import com.fw.springboot.pojo.Reservation.Reservation;
import com.fw.springboot.service.ReservationService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ReservationServiceImpl  extends ServiceImpl<ReservationMapper, Reservation> implements ReservationService {

    @Autowired
    ReservationMapper reservationMapper;

    @Override
    public int addReservation(String reservation) {
        log.info("reservation:{}",reservation);
        Gson gson = new Gson();
        Reservation resultReservation = gson.fromJson(reservation, Reservation.class);
        String name = resultReservation.getName();
        Integer age = resultReservation.getAge();
        String describe = resultReservation.getDescribe();
        String doctorname = resultReservation.getDoctorname();
        Integer gender = resultReservation.getGender();
        String userid = resultReservation.getUserid();
        String time = resultReservation.getTime();
        String phone = resultReservation.getPhone();
        //状态默认为0表示进行中
        int i = reservationMapper.insertReservation(null, name, gender, age, phone, doctorname, time, describe, 0, userid,null);
        return i;
    }

    @Override
    public int updateState(String reservation) {
        Gson gson = new Gson();
        Reservation resultReservation = gson.fromJson(reservation, Reservation.class);
        Integer state = resultReservation.getState();
        Integer id = resultReservation.getId();
        int i = reservationMapper.updateState(id,state);
        return i;
    }
}
