package com.ibase.backend.server;

import com.ibase.backend.module.javaapi.config.AppConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 项目的启动类
 *
 * @author 源码
 */
@SuppressWarnings("SpringComponentScan") //解决idea无法识别包参数问题
@EnableConfigurationProperties(AppConfig.class)
@EnableScheduling
@SpringBootApplication(scanBasePackages = {"${backend.info.base-package}.server", "${backend.info.base-package}.module"})
public class BackendServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(BackendServerApplication.class, args);
    }
}
