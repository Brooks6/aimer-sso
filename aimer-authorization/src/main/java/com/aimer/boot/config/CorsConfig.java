/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/12/12 14:07
 */
package com.aimer.boot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
public class CorsConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        // 1.允许的来源模式
        configuration.setAllowedOriginPatterns(Arrays.asList("*"));

        // 2.允许的HTTP方法
        configuration.setAllowedMethods(Arrays.asList(
                "GET",      // 获取资源
                "POST",     // 创建资源或提交数据
                "PUT",      // 更新资源
                "DELETE",   // 删除资源
                "OPTIONS"   // 预检请求（浏览器自动发送）
        ));

        // 3.允许的请求头
        // "*" 表示允许所有请求头
        // 包括：Authorization, Content-Type, X-Requested-With等
        configuration.setAllowedHeaders(Arrays.asList("*"));

        // 4.允许携带凭证
        // true: 允许携带Cookie、Authorization Header等
        configuration.setAllowCredentials(true);

        // 5.预检请求的缓存时间（秒）
        // 浏览器会缓存预检请求的结果
        // 3600秒 = 1小时
        // 在这段时间内，浏览器不会再次发送预检请求
        configuration.setMaxAge(3600L);

        // 6.注册CORS配置
        // 对所有路径（/**）应用CORS配置
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }
}
