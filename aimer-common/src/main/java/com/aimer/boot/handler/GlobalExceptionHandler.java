/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/19 15:13
 */
package com.aimer.boot.handler;

import com.aimer.boot.dal.Result;
import com.aimer.boot.enu.AimerException;
import com.aimer.boot.enu.ResultFailureEnum;
import com.aimer.boot.exception.ServiceException;
import com.aimer.boot.utils.ResultUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.validation.BindException;

import java.util.HashMap;
import java.util.List;

/**
 * 全局异常处理器
 *
 * @author Hongzhang Liu
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理自定义的业务异常
     */
    @ExceptionHandler(ServiceException.class)
    public Result handleServiceException(ServiceException e, HttpServletRequest request) {
        log.error("业务异常: {}, 请求URI: {}", e.getMessage(), request.getRequestURI(), e);
        return ResultUtil.custom(e.getCode(), e.getMessage(), new HashMap<>());
    }

    /**
     * 处理参数校验异常
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result handleMethodArgumentNotValidException(MethodArgumentNotValidException e, HttpServletRequest request) {
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
        String errorMessage = fieldErrors.isEmpty() ? "参数校验失败" : fieldErrors.get(0).getDefaultMessage();
        log.error("参数校验异常: {}, 请求URI: {}", errorMessage, request.getRequestURI(), e);
        return ResultUtil.custom(AimerException.PARAMS_CHECK_EXCEPTION.getCode(), errorMessage, new HashMap<>());
    }

    /**
     * 处理绑定异常
     */
    @ExceptionHandler(BindException.class)
    public Result handleBindException(BindException e, HttpServletRequest request) {
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
        String errorMessage = fieldErrors.isEmpty() ? "参数绑定失败" : fieldErrors.get(0).getDefaultMessage();
        log.error("参数绑定异常: {}, 请求URI: {}", errorMessage, request.getRequestURI(), e);
        return ResultUtil.custom(AimerException.PARAMS_BIND_EXCEPTION.getCode(), errorMessage, new HashMap<>());
    }

    /**
     * 处理其他未知异常
     */
    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e, HttpServletRequest request) {
        log.error("系统异常: {}, 请求URI: {}", e.getMessage(), request.getRequestURI(), e);
        return ResultUtil.custom(AimerException.UNKNOWN_EXCEPTION.getCode(), "系统繁忙，请稍后再试", new HashMap<>());
    }
}
