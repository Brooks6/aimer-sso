/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/12/15 16:39
 */
package com.aimer.boot.service;

import jakarta.servlet.http.HttpServletRequest;

public interface AimerAuthorizationService {

    /**
     * 授权端点增强处理
     *
     * @param clientId    客户端ID（OAuth 2.0标准参数）
     * @param redirectUri 重定向URI（应用的回调地址）
     * @param request     http请求体
     * @return 重定向URL
     */
    public String authorize(String clientId, String redirectUri, HttpServletRequest request);
}
