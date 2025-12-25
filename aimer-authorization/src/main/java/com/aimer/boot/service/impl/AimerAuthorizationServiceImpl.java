/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/12/15 16:40
 */
package com.aimer.boot.service.impl;

import com.aimer.boot.service.AimerAuthorizationService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Slf4j
@Service
public class AimerAuthorizationServiceImpl implements AimerAuthorizationService {

    @Override
    public String authorize(String clientId, String redirectUri, HttpServletRequest request) {
        try {
            // 1.获取当前认证session信息
            // 从cookies中获取
            Cookie[] cookies = request.getCookies();
            String aimerSessionId = cookies[0].getValue();

            // 2.检查用户是否已登录
            if (aimerSessionId != null) {
                // 3.用户已登录，生成SSO Token并重定向
                // 注意：这里使用URL编码，防止特殊字符导致URL错误
                String encodedRedirectUri = URLEncoder.encode(redirectUri, StandardCharsets.UTF_8);
                return "redirect:/sso/token?return_url=" + encodedRedirectUri;

            } else {
                // 4用户未登录，重定向到登录页面
                String encodedRedirectUri = URLEncoder.encode(redirectUri, StandardCharsets.UTF_8);
                return "redirect:/user/login?redirect_uri=" + encodedRedirectUri;
            }
        }catch (Exception e){
            log.error("授权失败: {}", e.getMessage(), e);
            return null;
        }
    }
}
