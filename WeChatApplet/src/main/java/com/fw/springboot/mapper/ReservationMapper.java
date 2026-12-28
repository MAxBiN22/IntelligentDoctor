package com.fw.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fw.springboot.pojo.Reservation.Reservation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.Date;
import java.util.List;

@Mapper
public interface ReservationMapper extends BaseMapper<Reservation> {
    int insertReservation(Integer id, String name, Integer gender, Integer age, String phone, String doctorname, String time,String describe,Integer state,String userid,Date date);
    @Select("select * from reservation where userid = #{userid}")
    List<Reservation> getReservationById(String userid);
    @Select("select * from reservation")
    List<Reservation> getReservation();
    @Update("update reservation set state = #{state} where id = #{id}")
    int updateState(Integer id,Integer state);
}
