/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/12/3 09:26
 */
package com.aimer.boot.utils;

import com.aimer.boot.dal.Result;
import com.aimer.boot.enu.ResultFailureEnum;
import com.aimer.boot.enu.ResultSuccessEnum;

import java.util.Map;

public class ResultUtil {

    /**
     * 返回map结果（完全自定义）
     *
     * @param code      返回码
     * @param message   返回消息
     * @param data      返回数据
     * @return {@link Map}
     */
    public static Result custom(int code, String message, Object data) {
        return new Result(code, message, data);
    }

    /**
     * 返回map结果（完全自定义）
     *
     * @param code      返回码
     * @param message   返回消息
     * @return {@link Map}
     */
    public static Result custom(int code, String message) {
        return new Result(code, message);
    }

    /**
     * 返回成功map结果（含数据）
     *
     * @param resultSuccessEnum    返回结果枚举类
     * @param data          数据
     * @return {@link Map}
     */
    public static Result success(ResultSuccessEnum resultSuccessEnum, Object data) {
        return new Result(resultSuccessEnum, data);
    }

    /**
     * 返回成功map结果（不含数据）
     *
     * @param resultSuccessEnum    返回结果枚举类
     * @return {@link Map}
     */
    public static Result success(ResultSuccessEnum resultSuccessEnum) {
        return new Result(resultSuccessEnum);
    }

    /**
     * 返回成功map结果（仅含信息）
     *
     * @param msg    返回消息
     * @return {@link Map}
     */
    public static Result success(String msg) {
        return new Result(msg);
    }

    /**
     * 返回失败map结果（含数据）
     *
     * @param resultFailureEnum    返回结果枚举类
     * @return {@link Map}
     */
    public static Result failure(ResultFailureEnum resultFailureEnum, Object data) {
        return new Result(resultFailureEnum, data);
    }

    /**
     * 返回失败map结果（不含数据）
     *
     * @param resultFailureEnum    返回结果枚举类
     * @return {@link Map}
     */
    public static Result failure(ResultFailureEnum resultFailureEnum) {
        return new Result(resultFailureEnum);
    }

    /**
     * 返回失败map结果（仅含信息）
     *
     * @param msg    返回信息
     * @return {@link Map}
     */
    public static Result failure(String msg) {
        return new Result(msg);
    }
}
