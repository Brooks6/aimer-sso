/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/12/25 09:08
 */
package com.aimer.boot.service.impl;

import com.aimer.boot.dal.AimeRegisteredClient;
import com.aimer.boot.dal.AimerAuthorization;
import com.aimer.boot.dal.AimerUser;
import com.aimer.boot.dal.Result;
import com.aimer.boot.enu.ResultFailureEnum;
import com.aimer.boot.enu.ResultSuccessEnum;
import com.aimer.boot.exception.ServiceException;
import com.aimer.boot.mapper.AimerAuthorizationMapper;
import com.aimer.boot.mapper.AimerRegisteredClientMapper;
import com.aimer.boot.mapper.AimerUserMapper;
import com.aimer.boot.service.AimerSSOService;
import com.aimer.boot.utils.BCryptUtil;
import com.aimer.boot.utils.JwtTokenUtils;
import com.aimer.boot.utils.ResultUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.Resource;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class AimerSSOServiceImpl implements AimerSSOService {

    @Resource
    private RedisTemplate redisTemplate;

    ObjectMapper objectMapper = new ObjectMapper();

    @Resource
    private RestTemplate restTemplate;

    /**
     * 授权服务器地址
     */
    @Value("${sso.auth-server-url:http://localhost:6666}")
    private String authServerUrl;

    @Resource
    private AimerAuthorizationMapper aimerAuthorizationMapper;

    @Resource
    private AimerRegisteredClientMapper aimerRegisteredClientMapper;

    @Resource
    private AimerUserMapper aimerUserMapper;

    @Resource
    private JwtTokenUtils jwtTokenUtils;

    @Value("${jwt.access-token-expiration-ms}")
    private long accessTokenExpirationMs;

    @Value("${jwt.refresh-token-expiration-ms}")
    private long refreshTokenExpirationMs;

    @Override
    public Result callBack(String clientId, String clientSecret, String ssoToken) {
        Map<String, Object> result = new HashMap<>();

        try {
            // 1.验证SSO Token
            String verifyUrl = authServerUrl + "/sso/verify-sso-token?sso_token=" + ssoToken;

            // 发送GET请求验证SSO Token
            // RestTemplate会自动处理HTTP请求和响应
            Result verifyResultTemp = restTemplate.getForObject(verifyUrl, Result.class);
            Map<String, Object> verifyResult = (Map<String, Object>)verifyResultTemp.getData();

            // 2.检查验证结果
            if (verifyResult == null || !Boolean.TRUE.equals(verifyResult.get("valid"))) {
                // SSO Token验证失败
                result.put("code", 500);
                result.put("message", "SSO Token验证失败");
                result.put("data", authServerUrl + "/user/login");
                return ResultUtil.failure(ResultFailureEnum.VERIFY_SSO_TOKEN_FAILURE, result);
            }

            // 3.获取用户信息
            // 从验证结果中提取用户名
            String account = (String) verifyResult.get("account");

            // 4.用用户信息换取Access Token
            Object data = this.genAccessToken(clientId, clientSecret, account).getData();
            String accessToken = ((AimerAuthorization) data).getAccessTokenValue();

            // 5.返回成功结果
            // 实际应该返回Access Token，这里简化处理
            result.put("success", true);
            result.put("message", "SSO登录成功");
            result.put("account", account);
            result.put("access_token", accessToken);  // 实际不应该返回SSO Token

        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "SSO验证失败: " + e.getMessage());

            // 记录异常堆栈（实际应该使用日志框架）
           log.error("SSO验证失败:{}", e.getMessage(), e);
           return ResultUtil.failure(ResultFailureEnum.OCCUR_EXCEPTION);
        }
        return ResultUtil.success(ResultSuccessEnum.VERIFY_SSO_TOKEN_SUCCESS ,result);
    }

    @Override
    public String generateSSOToken(String returnUrl, HttpServletRequest request) {
        String callbackUrl = returnUrl;
        try {
            // 1.获取当前登录用户信息
            // 从cookies中获取
            Cookie[] cookies = request.getCookies();
            String aimerSessionId = cookies[0].getValue();

            // 2.检查用户是否已登录
            // aimerSessionId为null表示未登录
            if (aimerSessionId == null) {
                // 用户未登录，重定向到登录页面
                // 登录成功后，会再次调用授权流程
                return "redirect:/user/login";
            }

            // 3.获取账号
            Object sessionInfoTemp = redisTemplate.opsForValue().get("session:" + aimerSessionId);
            if(sessionInfoTemp == null) {
                throw new ServiceException(500, "无效的会话id！");
            }
            HashMap sessionInfo = objectMapper.readValue(sessionInfoTemp.toString(), HashMap.class);
            String account = sessionInfo.get("account").toString();

            // 4.生成SSO Token
            String ssoToken = UUID.randomUUID().toString();

            // 5.存储SSO Token到Redis
            String redisKey = "sso:token:" + ssoToken;
            redisTemplate.opsForValue().set(redisKey, account, 5, TimeUnit.MINUTES);

            // 6.构建回调URL
            if (callbackUrl.contains("?")) {
                // URL已有参数，用&追加
                callbackUrl += "&sso_token=" + ssoToken;
            } else {
                // URL没有参数，用?追加
                callbackUrl += "?sso_token=" + ssoToken;
            }
            // 7.重定向到应用
            // 浏览器会自动跳转到callbackUrl
            // 应用会收到SSO Token，然后调用/sso/verify验证
            return "redirect:" + callbackUrl;
        }catch (Exception e) {
            log.error("生成SSO token失败: {}", e.getMessage(), e);
            return null;
        }
    }


    @Override
    public Result verifySSOToken(String ssoToken) {
        try {
            Map<String, Object> result = new HashMap<>();

            // 1.构建Redis Key
            String redisKey = "sso:token:" + ssoToken;

            // 2.从Redis查询SSO Token
            String account = (String) redisTemplate.opsForValue().get(redisKey);

            // 3.验证SSO Token是否有效
            if (account == null) {
                // Token无效或已过期
                result.put("valid", false);
                result.put("message", "SSO Token无效或已过期");
                return ResultUtil.failure(ResultFailureEnum.VERIFY_SSO_TOKEN_FAILURE, result);
            }

            // 4.验证成功，删除SSO Token
            // 验证后立即删除，防止重复使用
            redisTemplate.delete(redisKey);

            // 5.返回验证结果和用户信息
            result.put("valid", true);
            result.put("account", account);
            result.put("message", "SSO Token验证成功");

            return ResultUtil.success(ResultSuccessEnum.VERIFY_SSO_TOKEN_SUCCESS ,result);
        }catch (Exception e) {
            log.error("验证SSO token失败: {}", e.getMessage(), e);
            return ResultUtil.failure(ResultFailureEnum.OCCUR_EXCEPTION);
        }
    }

    @Override
    public Result genAccessToken(String clientId, String clientSecret, String account) {
        // 结果返回对象
        AimerAuthorization aimerAuthorization = new AimerAuthorization();
        try {
            // 1.检查clientId是否存在
            AimeRegisteredClient aimeRegisteredClient = aimerRegisteredClientMapper.selectOne(new QueryWrapper<AimeRegisteredClient>().eq("client_id", clientId));
            if(aimeRegisteredClient == null){
                throw new ServiceException(500, "客户端id不存在！");
            }
            // 2.检查secret是否匹配
            if(!BCryptUtil.matches(clientSecret, aimeRegisteredClient.getClientSecret())){
                throw new ServiceException(500, "客户端id匹配的密钥错误！");
            }
            // 3.检查用户名是否存在
            AimerUser aimerUser = aimerUserMapper.selectOne(new QueryWrapper<AimerUser>().eq("account", account));
            if(aimerUser == null){
                throw new ServiceException(500, "授权服务器中不存在该用户！");
            }
            // 4.如果access token没过期
            AimerAuthorization latestAccessToken = aimerAuthorizationMapper.selectOne(
                    new QueryWrapper<AimerAuthorization>()
                            .eq("principal_account", account)
                            .orderByDesc("access_token_expires_at")
                            .last("limit 1")
            );
            if(latestAccessToken != null && latestAccessToken.getAccessTokenExpiresAt() != null
                    && latestAccessToken.getAccessTokenExpiresAt().after(new Date())){
                // 5.access token 未过期，返回现有的token
                return ResultUtil.success(ResultSuccessEnum.CREATE_ACCESS_TOKEN_SUCCESS, latestAccessToken);
            }else {
                // 6.如果access token过期了
                aimerAuthorization.setId(UUID.randomUUID().toString());
                aimerAuthorization.setRegisteredClientId(clientId);
                aimerAuthorization.setPrincipalAccount(account);
                aimerAuthorization.setAccessTokenValue(jwtTokenUtils.generateAccessToken(aimerUser));
                aimerAuthorization.setAccessTokenExpiresAt(new Date(System.currentTimeMillis() + accessTokenExpirationMs));
                aimerAuthorization.setRefreshTokenValue(jwtTokenUtils.generateRefreshToken(aimerUser));
                aimerAuthorization.setRefreshTokenExpiresAt(new Date(System.currentTimeMillis() + refreshTokenExpirationMs));
                // 将信息插入到数据库中
                aimerAuthorizationMapper.insert(aimerAuthorization);
            }
            // 7.将信息返回给请求的客户端
        }catch (Exception e){
            log.error("为客户端 -" + clientId + "- 生成access token失败: {}", e.getMessage(), e);
            return ResultUtil.failure(ResultFailureEnum.OCCUR_EXCEPTION);
        }
        return ResultUtil.success(ResultSuccessEnum.CREATE_ACCESS_TOKEN_SUCCESS, aimerAuthorization);
    }

    @Override
    public Result verifyAccessToken(String accessToken) {
        AimerAuthorization latestAccessToken = new AimerAuthorization();
        try {
            latestAccessToken = aimerAuthorizationMapper.selectOne(
                    new QueryWrapper<AimerAuthorization>()
                            .eq("access_token_value", accessToken)
                            .orderByDesc("access_token_expires_at")
                            .last("limit 1")
            );
            if(latestAccessToken != null && latestAccessToken.getAccessTokenExpiresAt() != null
                    && latestAccessToken.getAccessTokenExpiresAt().after(new Date())){
                return ResultUtil.success(ResultSuccessEnum.VERIFY_ACCESS_TOKEN_SUCCESS);
            }else {
                return ResultUtil.failure(ResultFailureEnum.VERIFY_ACCESS_TOKEN_FAILURE);
            }
        }catch (Exception e){
            log.error("验证access token失败: {}", e.getMessage(), e);
            return ResultUtil.failure(ResultFailureEnum.OCCUR_EXCEPTION);
        }
    }
}
