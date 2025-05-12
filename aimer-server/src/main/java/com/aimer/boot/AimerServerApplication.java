package com.aimer.boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 *
 * 项目的启动类
 *
 */
@SpringBootApplication(scanBasePackages = {"com.aimer.boot"})
public class AimerServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(AimerServerApplication.class, args);
    }
}






