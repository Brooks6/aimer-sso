/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 15:11
 */
package com.aimer.boot.service.impl;

import com.aimer.boot.dal.AimerUser;
import com.aimer.boot.dal.Result;
import com.aimer.boot.enu.ResultFailureEnum;
import com.aimer.boot.enu.ResultSuccessEnum;
import com.aimer.boot.mapper.AimerUserMapper;
import com.aimer.boot.service.AimerLoginService;
import com.aimer.boot.utils.BCryptUtil;
import com.aimer.boot.utils.ResultUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class AimerLoginServiceImpl extends ServiceImpl<AimerUserMapper, AimerUser> implements AimerLoginService {

    @Resource
    private AimerUserMapper aimerUserMapper;

    @Resource
    private RedisTemplate redisTemplate;

    ObjectMapper objectMapper = new ObjectMapper();

    /**
     * @param params    登陆参数
     * @return {@link Result}
     */
    @Override
    public Result login(Map<String, Object> params, HttpServletRequest request) {
        // 结果返回对象
        Map<String, Object> result = new HashMap<>();
        try {
            String account = (String) params.get("account");
            String password = (String) params.get("password");
            AimerUser curUser = aimerUserMapper.selectOne(new QueryWrapper<AimerUser>().eq("account", account));
            if (curUser == null) {
                return ResultUtil.failure(ResultFailureEnum.LOGIN_ACCOUNT_NOT_EXIST_FAILURE);
            };
            if(!BCryptUtil.matches(password,curUser.getPassword())){
                return ResultUtil.failure(ResultFailureEnum.LOGIN_PASSWORD_NOT_CORRECT_FAILURE);
            }
            // 1.获取session
            HttpSession session = request.getSession();
            // 2.检查session是否为最新
            boolean isNew = session.isNew();
            result.put("sessionIsNew", isNew);
            // 3.获取session创建时间
            long createTime = session.getCreationTime();
            result.put("sessionCreationTime", createTime);
            // 4.获取session最后访问时间
            long lastAccessedTime = session.getLastAccessedTime();
            result.put("sessionLastAccessedTime", lastAccessedTime);
            // 5.获取session最大空闲时间
            int maxInactiveInterval = session.getMaxInactiveInterval();
            result.put("sessionMaxInactiveInterval", maxInactiveInterval);
            // 6.手动添加自定义信息
            result.put("loginTime", System.currentTimeMillis());
            result.put("loginIp", getClientIp(request));
            result.put("account", account);
            // 7.在redis中生成session
            // 如果存在
            Set<String> sessionKeys = redisTemplate.keys("session:*");
            if (sessionKeys != null && sessionKeys.size() > 0) {
                // 2. 遍历检查每个session的内容
                for (String key : sessionKeys) {
                    Map<String, Object> curData = objectMapper.readValue((String) redisTemplate.opsForValue().get(key), Map.class);
                    String curAccount = (String) curData.get("account");
                    // 3. 如果session中包含该用户名，直接返回
                    if (curAccount != null && curAccount.equals(account)) {
                        result.put("sessionId", key);
                    }
                }
                // 如果不存在
            }else {
                String sessionId = session.getId();
                result.put("sessionId", sessionId);
                String redisKey = "session:" + sessionId;
                redisTemplate.opsForValue().set(redisKey, objectMapper.writeValueAsString(result), 5, TimeUnit.MINUTES);
            }
        }catch (Exception e){
            log.error("用户登录异常：{}", e.getMessage(), e);
            return ResultUtil.failure(ResultFailureEnum.CREATE_ACCESS_TOKEN_FAILURE);
        }
        result.put("message", "Session创建成功");
        return ResultUtil.success(ResultSuccessEnum.CREATE_SESSION_SUCCESS, result);
    }

    /**
     * 获取客户端ip
     *
     * @param request   发送的请求
     * @return {@link String}
     */
    private String getClientIp(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
            return xForwardedFor.split(",")[0].trim();
        }
        String xRealIp = request.getHeader("X-Real-IP");
        if (xRealIp != null && !xRealIp.isEmpty()) {
            return xRealIp;
        }
        return request.getRemoteAddr();
    }
}
