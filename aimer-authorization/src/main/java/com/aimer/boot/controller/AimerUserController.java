/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 15:10
 */
package com.aimer.boot.controller;

import com.aimer.boot.annotation.LogRecord;
import com.aimer.boot.dal.AimerUser;
import com.aimer.boot.dal.Result;
import com.aimer.boot.enu.ResultSuccessEnum;
import com.aimer.boot.service.AimerUserService;
import com.aimer.boot.utils.ResultUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class AimerUserController {

    @Resource
    public AimerUserService aimerUserService;

    /**
     * 登陆
     *
     * @param account   同时支持邮箱和手机号作为登陆账号
     * @param password  明文密码
     * @return {@link Result}
     */
    @PostMapping("/login")
    public Result login(@RequestParam("account") String account,@RequestParam("password") String password, HttpServletRequest request,HttpServletResponse response) {
        return ResultUtil.success("登陆成功！");
    }
}
