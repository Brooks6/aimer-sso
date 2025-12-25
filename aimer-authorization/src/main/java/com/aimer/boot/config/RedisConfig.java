/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/12/15 10:34
 */
package com.aimer.boot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);

        // 1.Key序列化器
        StringRedisSerializer stringSerializer = new StringRedisSerializer();
        template.setKeySerializer(stringSerializer);

        // 2.Value序列化器
        template.setValueSerializer(stringSerializer);

        // 3.Hash Key序列化器
        // Hash结构的Key也使用String序列化
        template.setHashKeySerializer(stringSerializer);

        // 4.Hash Value序列化器
        // Hash结构的Value也使用String序列化
        template.setHashValueSerializer(stringSerializer);

        // 5.设置默认序列化器
        // 如果没有明确指定，使用String序列化
        template.setDefaultSerializer(stringSerializer);

        // 6.初始化RedisTemplate
        template.afterPropertiesSet();

        return template;
    }
}
