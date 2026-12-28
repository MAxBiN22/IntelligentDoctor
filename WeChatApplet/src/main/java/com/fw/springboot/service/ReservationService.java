package com.fw.springboot.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.fw.springboot.pojo.Reservation.Reservation;

public interface ReservationService extends IService<Reservation> {
    int addReservation(String reservation);
    int updateState(String reservation);
}
