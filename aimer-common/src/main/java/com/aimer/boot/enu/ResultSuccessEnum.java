/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/12/3 09:32
 */
package com.aimer.boot.enu;

import lombok.Getter;

@Getter
public enum ResultSuccessEnum {

    LOGIN_SUCCESS(200, "登陆成功！"),
    SMS_SEND_SUCCESS(200, "短信发送请求已接收，正在处理中！"),
    SMS_CHECK_SUCCESS(200, "短信验证码验证成功！"),
    REGISTER_SUCCESS(200, "注册成功！"),
    SUCCESS_TEST(200, "测试专用，成功返回结果示例！");

    private final int code;
    private final String message;

    ResultSuccessEnum(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
