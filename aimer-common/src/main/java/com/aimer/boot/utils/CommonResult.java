/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/16 10:08
 */
package com.aimer.boot.utils;

import com.aimer.boot.enu.ResultCode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CommonResult {
    /**
     *  返回码
     */
    Integer code;

    /**
     *  返回信息
     */
    String msg;

    /**
     *  返回数据
     */
    Object data;

    public static CommonResult success(String msg, Object data) {return new CommonResult(ResultCode.SUCCESS.getCode(), msg, data);}

    public static CommonResult success(Object data) {return new CommonResult(ResultCode.SUCCESS.getCode(), "成功", data);}

    public static CommonResult fail(String msg, Object data){return new CommonResult(ResultCode.SERVER_ERROR.getCode(), msg, data);}

    public static CommonResult fail(Object data){return new CommonResult(ResultCode.SERVER_ERROR.getCode(), "失败", data);}

    public static CommonResult custom(Integer code, String msg, Object data){return new CommonResult(code, msg, data);}
}
