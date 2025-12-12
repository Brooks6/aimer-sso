/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/12/3 09:48
 */
package com.aimer.boot.dal;

import com.aimer.boot.enu.ResultFailureEnum;
import com.aimer.boot.enu.ResultSuccessEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result {

    /**
     *  返回状态码
     */
    int code;

    /**
     *  返回消息
     */
    String message;

    /**
     *  携带数据
     */
    Object data;

    public Result(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public Result(String message) {
        this.message = message;
    }

    public Result(ResultSuccessEnum resultSuccessEnum) {
        this.code = resultSuccessEnum.getCode();
        this.message = resultSuccessEnum.getMessage();
    }

    public Result(ResultSuccessEnum resultSuccessEnum, Object data) {
        this.code = resultSuccessEnum.getCode();
        this.message = resultSuccessEnum.getMessage();
        this.data = data;
    }

    public Result(ResultFailureEnum resultFailureEnum) {
        this.code = resultFailureEnum.getCode();
        this.message = resultFailureEnum.getMessage();
    }

    public Result(ResultFailureEnum resultFailureEnum, Object data) {
        this.code = resultFailureEnum.getCode();
        this.message = resultFailureEnum.getMessage();
        this.data = data;
    }
}
