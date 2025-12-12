/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/12/12 11:29
 */
package com.aimer.boot.enu;

import lombok.Getter;

@Getter
public enum AimerException {

    PARAMS_CHECK_EXCEPTION(500, "参数校验异常！"),
    PARAMS_BIND_EXCEPTION(500, "参数绑定异常！"),
    UNKNOWN_EXCEPTION(500, "未知异常！");

    private final int code;
    private final String message;

    AimerException(int code, String message) {
        this.code = code;
        this.message = message;
    }
}

