/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/6/3 15:47
 */
package com.aimer.boot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    @Order(1)  // 优先级1，最高优先级
    public SecurityFilterChain sessionFilterChain(HttpSecurity http) throws Exception {
        http
                // 关键：使用securityMatcher限制此过滤器链的作用范围
                // 只处理需要Session的路径
                .securityMatcher(
                        "/oauth2/**",      // OAuth 2.0授权端点
                        "/user/login",          // 登录页面
                        "/logout",         // 登出页面
                        "/sso/**"          // SSO相关端点
                )

                // CORS配置
                .cors(Customizer.withDefaults())

                // CSRF配置（Session需要CSRF保护）
                .csrf(csrf -> csrf.disable())  // 开发环境禁用，生产环境应该启用

                // 会话管理配置（关键：有状态Session）
                .sessionManagement(session -> session
                        // IF_REQUIRED：如果需要Session就创建（默认值）
                        // 这样OAuth 2.0授权服务器可以创建Session存储用户登录状态
                        .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                        // 同一用户最多允许1个Session（可选）
                        .maximumSessions(1)
                )

                // 请求授权配置
                .authorizeHttpRequests(authz -> authz
                        // 登录和登出页面允许所有人访问
                        .requestMatchers("/user/login").permitAll()
                        // OAuth 2.0授权端点需要认证（用户必须先登录）
                        .requestMatchers("/oauth2/**").permitAll()
                        // SSO端点需要认证
                        .requestMatchers("/sso/**").permitAll()
                        // 其他路径需要认证
                        .anyRequest().authenticated()
                );

        return http.build();
    }

    /**
     * 兜底过滤器链（优先级2，最低优先级）
     *
     */
    @Bean
    @Order(2)  // 优先级2，最低优先级
    public SecurityFilterChain defaultFilterChain(HttpSecurity http) throws Exception {
        http
                // 不设置securityMatcher，匹配所有其他请求
                .authorizeHttpRequests(authz -> authz
                        // 默认允许所有请求（根据实际需求调整）
                        .anyRequest().permitAll()
                )
                .csrf(csrf -> csrf.disable());

        return http.build();
    }
}
