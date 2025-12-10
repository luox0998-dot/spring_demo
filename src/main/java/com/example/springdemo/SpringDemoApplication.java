package com.example.springdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan;

/**
 * 项目启动类
 * 说明：
 * - 本项目演示了基于 Spring Boot + MyBatis 的后端接口
 * - 同时配套一个简单的 Vue 前端页面（通过静态服务器预览）
 */
@SpringBootApplication
@MapperScan("com.example.springdemo.mapper")
public class SpringDemoApplication {

    public static void main(String[] args) {
        // 启动 Spring Boot 应用
        SpringApplication.run(SpringDemoApplication.class, args);
    }
}

