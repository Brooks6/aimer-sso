/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/16 10:16
 */
package com.aimer.boot.enu;

public enum ResultCode {
    /**
     * 错误代码集合
     */
    SUCCESS(200),
    BAD_REQUEST(400),
    UNAUTHORIZED(401),
    NOT_FOUND(404),
    SERVER_ERROR(500);

    /**
     * 错误代码
     */
    private final int code;

    ResultCode(int code) {this.code = code;}

    public int getCode() {return code;}
}
