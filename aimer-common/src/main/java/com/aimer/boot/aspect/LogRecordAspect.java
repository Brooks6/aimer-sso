/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/28 14:10
 */
package com.aimer.boot.aspect;

import com.aimer.boot.annotation.LogRecord;
import com.aimer.boot.dal.AimerLog;
import com.aimer.boot.dal.AimerUser;
import com.aimer.boot.service.AimerLogService;
import com.aimer.boot.utils.JwtTokenUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.util.Date;

@Aspect
@Component
@Slf4j
public class LogRecordAspect {

    @Autowired
    private AimerLogService aimerLogService;

    @Autowired
    private JwtTokenUtils jwtTokenUtils;

    @Autowired
    private ObjectMapper objectMapper;

    /**
     * 环绕通知，记录方法执行日志
     *
     * @param joinPoint 连接点
     * @return Object 方法执行结果
     * @throws Throwable 异常
     */
    @Around("@annotation(com.aimer.boot.annotation.LogRecord)")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {

        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        LogRecord logRecord = method.getAnnotation(LogRecord.class);

        HttpServletRequest request = getHttpServletRequest();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = method.getName();

        // 获取用户信息
        AimerUser currentUser = getCurrentUser(request);

        // 构建日志对象
        AimerLog aimerLog = new AimerLog();
        aimerLog.setUserId(currentUser != null ? currentUser.getId().intValue() : null);
        aimerLog.setUsername(currentUser != null ? currentUser.getUsername() : "匿名用户");
        aimerLog.setModule(logRecord.module().isEmpty() ? className : logRecord.module());
        aimerLog.setOperationType(logRecord.type().getDescription());
        aimerLog.setDes(logRecord.des().isEmpty() ? methodName : logRecord.des());
        aimerLog.setIp(getClientIpAddress(request));
        aimerLog.setOperationTime(new Date());

        // 记录请求参数
        if (logRecord.recordParams()) {
            Object[] args = joinPoint.getArgs();
            if (args != null && args.length > 0) {
                try {
                    String paramsJson = objectMapper.writeValueAsString(args);
                    aimerLog.setParamsWithTruncation(paramsJson);
                } catch (Exception e) {
                    aimerLog.setParams("[参数序列化失败: " + e.getMessage() + "]");
                }
            }
        }

        Object result;
        Exception exception = null;

        try {
            // 执行目标方法
            result = joinPoint.proceed();
            aimerLog.setDesWithTruncation(aimerLog.getDes() + " [执行成功]");
        } catch (Exception e) {
            exception = e;
            if (logRecord.recordException()) {
                String errorMsg = e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName();
                aimerLog.setDesWithTruncation(aimerLog.getDes() + " [执行失败: " + errorMsg + "]");
            }
            throw e;
        } finally {
            // 异步保存日志
            saveLogAsync(aimerLog);
        }

        return result;
    }

    /**
     * 异步保存日志
     *
     * @param aimerLog 日志实体
     */
    private void saveLogAsync(AimerLog aimerLog) {
        try {
            aimerLogService.saveLog(aimerLog);
        } catch (Exception e) {
            log.error("保存操作日志失败: {}", e.getMessage());
        }
    }

    /**
     * 获取当前登录用户
     *
     * @param request HTTP请求对象
     * @return AimerUser 用户信息
     */
    private AimerUser getCurrentUser(HttpServletRequest request) {
        try {
            if (request == null) return null;

            String token = getTokenFromRequest(request);
            if (token == null || token.isEmpty()) return null;

            if (jwtTokenUtils.validateToken(token)) {
                Long userId = jwtTokenUtils.getUserIdFromToken(token);
                String username = jwtTokenUtils.getUsernameFromToken(token);

                if (userId != null && username != null) {
                    AimerUser user = new AimerUser();
                    user.setId(userId);
                    user.setUsername(username);
                    return user;
                }
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 从请求中获取token
     *
     * @param request HTTP请求对象
     * @return String token字符串
     */
    private String getTokenFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return request.getParameter("token");
    }

    /**
     * 获取HttpServletRequest
     *
     * @return HttpServletRequest 请求对象
     */
    private HttpServletRequest getHttpServletRequest() {
        try {
            ServletRequestAttributes attributes =
                    (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            return attributes != null ? attributes.getRequest() : null;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 获取客户端IP地址
     *
     * @param request HTTP请求对象
     * @return String IP地址
     */
    private String getClientIpAddress(HttpServletRequest request) {
        if (request == null) return "unknown";

        String[] headerNames = {
                "X-Forwarded-For", "X-Real-IP", "Proxy-Client-IP",
                "WL-Proxy-Client-IP", "HTTP_CLIENT_IP", "HTTP_X_FORWARDED_FOR"
        };

        for (String headerName : headerNames) {
            String ip = request.getHeader(headerName);
            if (ip != null && !ip.isEmpty() && !"unknown".equalsIgnoreCase(ip)) {
                if (ip.contains(",")) {
                    ip = ip.split(",")[0].trim();
                }
                return ip;
            }
        }

        return request.getRemoteAddr();
    }
}
