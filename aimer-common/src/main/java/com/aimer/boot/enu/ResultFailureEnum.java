/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/12/3 09:32
 */
package com.aimer.boot.enu;

import lombok.Getter;

@Getter
public enum ResultFailureEnum {

    LOGIN_FAILURE(500, "登陆失败！"),
    SMS_SEND_FAILURE(500, "短信发送请求失败，请稍后再试！"),
    SMS_CHECK_FAILURE(500, "短信验证码验证失败！"),
    LOGIN_ACCOUNT_NOT_EXIST_FAILURE(500, "登陆失败，账号不存在！"),
    LOGIN_PASSWORD_NOT_CORRECT_FAILURE(500, "登陆失败，密码错误！");

    private final int code;
    private final String message;

    ResultFailureEnum(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
