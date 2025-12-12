/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/19 14:44
 */
package com.aimer.boot.utils;

import com.aimer.boot.enu.ResultFailureEnum;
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
     * @param resultFailureEnum 错误码枚举
     */
    public static void throwServiceException(ResultFailureEnum resultFailureEnum) {
        throw new ServiceException(resultFailureEnum.getCode(), resultFailureEnum.getMessage());
    }

    /**
     * 抛出服务异常
     *
     * @param resultFailureEnum 错误码枚举
     * @param message 自定义错误消息
     */
    public static void throwServiceException(ResultFailureEnum resultFailureEnum, String message) {
        throw new ServiceException(resultFailureEnum.getCode(), message);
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
}
