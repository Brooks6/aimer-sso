/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 15:10
 */
package com.aimer.boot.controller;

import com.aimer.boot.dal.Result;
import com.aimer.boot.service.AimerSSOService;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sso")
public class AimerSSOController {

    @Resource
    private AimerSSOService aimerSSOService;

    /**
     * SSO回调端点
     *
     * @param ssoToken     SSO Token（从URL参数中获取）
     * @param clientId     请求客户端id
     * @param clientSecret 请求客户端密钥
     * @return 验证结果和Token信息
     */
    @GetMapping("/callback")
    public Result callback(@RequestParam("clientId") String clientId,
                           @RequestParam("clientSecret") String clientSecret,
                           @RequestParam("ssoToken") String ssoToken) {
        return aimerSSOService.callBack(clientId, clientSecret, ssoToken);
    }

    /**
     * 生成SSO Token
     *
     * @param returnUrl 回调地址（应用的地址，可以是IP或域名）
     * @param request   http请求
     * @return 重定向到应用，URL中携带SSO Token
     * @throws JsonProcessingException
     */
    @GetMapping("/token")
    public String generateSSOToken(@RequestParam("return_url") String returnUrl, HttpServletRequest request) throws JsonProcessingException {
        return aimerSSOService.generateSSOToken(returnUrl, request);
    }

    /**
     * 验证SSO Token并返回用户信息
     *
     * @param ssoToken SSO Token（从URL参数中获取）
     * @return 验证结果和用户信息
     */
    @GetMapping("/verify-sso-token")
    public Result verifySSOToken(@RequestParam("sso_token") String ssoToken) {
        return aimerSSOService.verifySSOToken(ssoToken);
    }

    /**
     * 验证SSO Token并返回用户信息
     *
     * @param accessToken access token（从URL参数中获取）
     * @return 验证结果和用户信息
     */
    @GetMapping("/verify-access-token")
    public Result verifyAccessToken(@RequestParam("access_token") String accessToken) {
        return aimerSSOService.verifyAccessToken(accessToken);
    }
}
