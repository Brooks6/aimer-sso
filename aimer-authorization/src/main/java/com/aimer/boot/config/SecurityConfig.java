/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/6/3 15:47
 */
package com.aimer.boot.config;

import com.aimer.boot.entrypoint.JwtAuthenticationEntryPoint;
import com.aimer.boot.filter.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 使用默认的CORS配置
                .cors(Customizer.withDefaults())
                // 禁用CSRF
                .csrf(csrf -> csrf.disable())
                // 异常处理配置
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(jwtAuthenticationEntryPoint)
                )
                // 会话管理配置
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                // 请求授权配置
                .authorizeHttpRequests(authz -> authz
                        // 允许访问的公开接口
                        .requestMatchers("/user/login", "/user/register").permitAll()
                        .requestMatchers("/aes/**").permitAll()
                        .requestMatchers("/druid/**").permitAll()
                        .requestMatchers("/error").permitAll()
                        // 其他所有接口都需要认证
                        .anyRequest().authenticated()
                );

        // 添加JWT过滤器
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
