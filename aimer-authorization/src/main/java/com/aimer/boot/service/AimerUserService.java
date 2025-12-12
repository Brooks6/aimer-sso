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
import jakarta.servlet.http.HttpServletResponse;

public interface AimerUserService extends IService<AimerUser> {
    /**
     * 登陆
     *
     * @param account   同时支持邮箱和手机号作为登陆账号
     * @param password  明文密码
     * @return {@link Result}
     */
    public Result login(String account, String password, HttpServletRequest request, HttpServletResponse response);
}
