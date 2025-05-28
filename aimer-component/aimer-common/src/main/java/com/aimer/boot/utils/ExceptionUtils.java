/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/19 14:44
 */
package com.aimer.boot.utils;

import com.aimer.boot.enu.ErrorCode;
import com.aimer.boot.exception.ServiceException;

/**
 * 异常工具类
 *
 * @author Hongzhang Liu
 */
public class ExceptionUtils {

    /**
     * 抛出服务异常
     *
     * @param errorCode 错误码枚举
     */
    public static void throwServiceException(ErrorCode errorCode) {
        throw new ServiceException(errorCode.getCode(), errorCode.getMessage());
    }

    /**
     * 抛出服务异常
     *
     * @param errorCode 错误码枚举
     * @param message 自定义错误消息
     */
    public static void throwServiceException(ErrorCode errorCode, String message) {
        throw new ServiceException(errorCode.getCode(), message);
    }

    /**
     * 抛出服务异常
     *
     * @param code 错误码
     * @param message 错误消息
     */
    public static void throwServiceException(Integer code, String message) {
        throw new ServiceException(code, message);
    }

    /**
     * 抛出服务异常，使用默认错误码
     *
     * @param message 错误消息
     */
    public static void throwServiceException(String message) {
        throw new ServiceException(message);
    }

    /**
     * 条件判断，如果条件为true则抛出异常
     *
     * @param condition 条件
     * @param errorCode 错误码枚举
     */
    public static void throwIf(boolean condition, ErrorCode errorCode) {
        if (condition) {
            throwServiceException(errorCode);
        }
    }

    /**
     * 条件判断，如果对象为null则抛出异常
     *
     * @param obj 对象
     * @param errorCode 错误码枚举
     */
    public static void throwIfNull(Object obj, ErrorCode errorCode) {
        if (obj == null) {
            throwServiceException(errorCode);
        }
    }

    /**
     * 条件判断，如果对象不为null则抛出异常
     *
     * @param obj 对象
     * @param errorCode 错误码枚举
     */
    public static void throwIfNotNull(Object obj, ErrorCode errorCode) {
        if (obj != null) {
            throwServiceException(errorCode);
        }
    }
}
