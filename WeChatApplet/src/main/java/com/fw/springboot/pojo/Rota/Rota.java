package com.fw.springboot.pojo.Rota;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("rota")
public class Rota {
    private Integer id;
    private String name;
    private String vocationalskill;
    private String workdate;
    private String photo;
}
