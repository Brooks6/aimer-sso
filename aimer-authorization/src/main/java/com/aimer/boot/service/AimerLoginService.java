/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 15:10
 */
package com.aimer.boot.service;

import com.aimer.boot.dal.AimerUser;
import com.aimer.boot.dal.Result;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Map;

public interface AimerLoginService extends IService<AimerUser> {
    /**
     * 登陆
     *
     * @param params    登陆参数
     * @return {@link Result}
     */
    public Result login(Map<String, Object> params, HttpServletRequest request);
}
