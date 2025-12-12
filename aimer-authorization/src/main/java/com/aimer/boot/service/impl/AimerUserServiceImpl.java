/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 15:11
 */
package com.aimer.boot.service.impl;

import com.aimer.boot.dal.AimerUser;
import com.aimer.boot.dal.LoginResponse;
import com.aimer.boot.dal.Result;
import com.aimer.boot.mapper.AimerUserMapper;
import com.aimer.boot.service.AimerUserService;
import com.aimer.boot.utils.ResultUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

@Service
public class AimerUserServiceImpl extends ServiceImpl<AimerUserMapper, AimerUser> implements AimerUserService {

    @Resource
    private AimerUserMapper aimerUserMapper;

    /**
     * @param account   同时支持邮箱和手机号作为登陆账号
     * @param password  明文密码
     * @return {@link Result}
     */
    @Override
    public Result login(String account, String password, HttpServletRequest request, HttpServletResponse response) {
        return ResultUtil.success("登陆成功！");
    }
}
