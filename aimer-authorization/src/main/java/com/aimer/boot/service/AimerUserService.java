/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 15:10
 */
package com.aimer.boot.service;

import com.aimer.boot.dal.AimerUser;
import com.aimer.boot.dal.LoginResponse;
import com.aimer.boot.utils.CommonResult;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface AimerUserService extends IService<AimerUser> {

    /**
     * 注册
     *
     * @param user  注册用户实体信息
     * @return {@link AimerUser}
     */
    public AimerUser register(AimerUser user);

    /**
     * 逻辑删/恢复
     *
     * @param id  用户id
     * @return {@link AimerUser}
     */
    public String logicDelete(Long id);

    /**
     * 真实删
     *
     * @param id  用户id
     * @return {@link AimerUser}
     */
    public String realDelete(Long id);

    /**
     * 登陆
     *
     * @param account   同时支持邮箱和手机号作为登陆账号
     * @param password  明文密码
     * @return {@link CommonResult}
     */
    public LoginResponse login(String account, String password, HttpServletRequest request, HttpServletResponse response);
}
