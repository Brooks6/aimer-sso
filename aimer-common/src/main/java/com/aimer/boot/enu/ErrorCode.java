/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/19 14:42
 */
package com.aimer.boot.enu;

import lombok.Getter;

/**
 * 错误码枚举
 *
 * @author Hongzhang Liu
 */
@Getter
public enum ErrorCode {

    // 通用错误码
    SUCCESS(200, "操作成功"),
    SYSTEM_ERROR(500, "系统错误"),
    PARAM_ERROR(400, "参数错误"),
    UNAUTHORIZED(401, "未授权"),
    FORBIDDEN(403, "禁止访问"),
    NOT_FOUND(404, "资源不存在"),

    // 用户相关错误码 (1000-1999)
    USER_NOT_FOUND(1001, "用户不存在"),
    USER_ALREADY_EXISTS(1002, "用户已存在"),
    PASSWORD_ERROR(1003, "密码错误"),
    ACCOUNT_LOCKED(1004, "账号已锁定"),
    ACCOUNT_NOT_ACTIVATED(1005, "账号未激活"),

    // 权限相关错误码 (2000-2999)
    PERMISSION_DENIED(2001, "权限不足"),
    TOKEN_EXPIRED(2002, "令牌已过期"),
    TOKEN_INVALID(2003, "无效的令牌"),

    // 业务相关错误码 (3000-3999)
    OPERATION_FAILED(3001, "操作失败"),
    DATA_ALREADY_EXISTS(3002, "数据已存在"),
    DATA_NOT_FOUND(3003, "数据不存在");

    /**
     * 错误码
     */
    private final Integer code;

    /**
     * 错误消息
     */
    private final String message;

    ErrorCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}
