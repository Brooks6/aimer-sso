package com.aimer.boot;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 *
 * 项目的启动类
 *
 */
@SpringBootApplication(scanBasePackages = {"com.aimer.boot"})
@MapperScan(basePackages = {"com.aimer.boot.mapper"})
public class AimerServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(AimerServerApplication.class, args);
    }
}






