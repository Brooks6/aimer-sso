/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/12/12 14:10
 */
package com.aimer.boot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate() {
        RestTemplate restTemplate = new RestTemplate();

        // 1.配置请求工厂
        ClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();

        // 2.设置连接超时时间（毫秒）
        // 如果5秒内无法建立连接，抛出异常
        ((SimpleClientHttpRequestFactory) factory).setConnectTimeout(5000);

        // 3.设置读取超时时间（毫秒）
        // 如果10秒内没有收到响应，抛出异常
        ((SimpleClientHttpRequestFactory) factory).setReadTimeout(10000);

        restTemplate.setRequestFactory(factory);

        return restTemplate;
    }
}
