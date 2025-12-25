/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/12/25 09:06
 */
package com.aimer.boot.service;

import com.aimer.boot.dal.Result;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.servlet.http.HttpServletRequest;

public interface AimerSSOService {

    /**
     * SSO回调端点
     *
     * @param ssoToken     SSO Token（从URL参数中获取）
     * @param clientId     请求客户端id
     * @param clientSecret 请求客户端密钥
     * @return 验证结果和Token信息
     */
    public Result callBack(String clientId, String clientSecret, String ssoToken);

    /**
     * 生成SSO Token
     *
     * @param returnUrl 回调地址（应用的地址，可以是IP或域名）
     * @param request   http请求
     * @return 重定向到应用，URL中携带SSO Token
     * @throws JsonProcessingException
     */
    public String generateSSOToken(String returnUrl, HttpServletRequest request);

    /**
     * 验证SSO Token并返回用户信息
     *
     * @param ssoToken SSO Token（从URL参数中获取）
     * @return 验证结果和用户信息
     */
    public Result verifySSOToken(String ssoToken);

    /**
     * 生成访问token
     *
     * @param clientId     客户端id
     * @param clientSecret 客户端密钥
     * @param account      账号
     * @return {@link Result}
     */
    public Result genAccessToken(String clientId, String clientSecret, String account);

    /**
     * 验证SSO Token并返回用户信息
     *
     * @param accessToken access token（从URL参数中获取）
     * @return 验证结果和用户信息
     */
    public Result verifyAccessToken(String accessToken);
}
