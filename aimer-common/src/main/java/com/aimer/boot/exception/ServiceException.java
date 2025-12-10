/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/19 14:44
 */
package com.aimer.boot.exception;

import lombok.Getter;

/**
 * 服务层通用异常
 *
 * @author Hongzhang Liu
 */
@Getter
public class ServiceException extends RuntimeException {

    /**
     * 错误码
     */
    private final Integer code;

    /**
     * 错误消息
     */
    private final String message;

    /**
     * 默认错误码
     */
    private static final Integer DEFAULT_CODE = 500;

    /**
     * 默认错误消息
     */
    private static final String DEFAULT_MESSAGE = "服务异常";

    /**
     * 默认构造函数，使用默认错误码和消息
     */
    public ServiceException() {
        this(DEFAULT_CODE, DEFAULT_MESSAGE);
    }

    /**
     * 仅指定错误消息的构造函数
     *
     * @param message 错误消息
     */
    public ServiceException(String message) {
        this(DEFAULT_CODE, message);
    }

    /**
     * 指定错误码和错误消息的构造函数
     *
     * @param code 错误码
     * @param message 错误消息
     */
    public ServiceException(Integer code, String message) {
        super(message);
        this.code = code;
        this.message = message;
    }

    /**
     * 包含原始异常的构造函数
     *
     * @param code 错误码
     * @param message 错误消息
     * @param cause 原始异常
     */
    public ServiceException(Integer code, String message, Throwable cause) {
        super(message, cause);
        this.code = code;
        this.message = message;
    }

    /**
     * 包含原始异常，使用默认错误码的构造函数
     *
     * @param message 错误消息
     * @param cause 原始异常
     */
    public ServiceException(String message, Throwable cause) {
        this(DEFAULT_CODE, message, cause);
    }
}
