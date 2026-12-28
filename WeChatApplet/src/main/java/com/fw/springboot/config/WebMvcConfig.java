package com.fw.springboot.config;


import com.fw.springboot.interceptor.UserLoginInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    /**
     * 注册自定义拦截器
     * @param registry ·
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new UserLoginInterceptor())
                .addPathPatterns("/**") // 拦截地址
                .excludePathPatterns("/userInfo/login")// 开放登录路径
                .excludePathPatterns("/userInfo/upLoadAvatarUsername")
                .excludePathPatterns("/product/**")
                .excludePathPatterns("/webSocket/getDoctor")
                .excludePathPatterns("/webSocket/getDoctorList")
                .excludePathPatterns("/userInfo/getDoctorName")
                .excludePathPatterns("/uploadImage/**")
                .excludePathPatterns("/Rota/getRota")
                .excludePathPatterns("/HealthPopularization/getHealthPopularizationShow")
                .excludePathPatterns("/HealthPopularization/getHealthPopularizationById")
                .excludePathPatterns("/HealthPopularization/getHealthPopularization")
                .excludePathPatterns("/Management/login");
    }

}