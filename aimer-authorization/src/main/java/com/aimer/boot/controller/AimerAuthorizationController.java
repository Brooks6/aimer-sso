package com.aimer.boot.controller;

import com.aimer.boot.service.AimerAuthorizationService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/**
 * 授权端点增强控制器
 *
 * 作用：
 * 1. 拦截OAuth 2.0授权请求
 * 2. 检查用户是否已登录
 * 3. 如果已登录，生成SSO Token并重定向
 * 4. 如果未登录，重定向到登录页面
 *
 * 注意：
 * 这个控制器是对标准OAuth 2.0流程的增强
 * 标准流程中，授权服务器会自动处理授权请求
 * 但为了支持跨域SSO，我们需要自定义处理逻辑
 */
@Controller
@RequestMapping("/oauth2")
public class AimerAuthorizationController {

    @Resource
    private AimerAuthorizationService aimerAuthorizationService;

    /**
     * 授权端点增强处理
     *
     * @param clientId    客户端ID（OAuth 2.0标准参数）
     * @param redirectUri 重定向URI（应用的回调地址）
     * @param request     http请求体
     * @return 重定向URL
     */
    @GetMapping("/authorize")
    public String authorize(
            @RequestParam("client_id") String clientId,
            @RequestParam("redirect_uri") String redirectUri,
            HttpServletRequest request) {
        return aimerAuthorizationService.authorize(clientId, redirectUri, request);
    }
}
