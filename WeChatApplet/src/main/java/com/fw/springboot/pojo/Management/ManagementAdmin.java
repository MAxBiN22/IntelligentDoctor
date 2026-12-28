package com.fw.springboot.pojo.Management;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ManagementAdmin {
    private Long id;
    private String username;
    private String password;
}
