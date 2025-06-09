/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 15:10
 */
package com.aimer.boot.controller;

import com.aimer.boot.annotation.LogRecord;
import com.aimer.boot.dal.AimerUser;
import com.aimer.boot.service.AimerUserService;
import com.aimer.boot.utils.CommonResult;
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
     * 注册
     *
     * @param user  注册用户实体信息
     * @return {@link CommonResult}
     */
    @LogRecord(des = "注册", module = "user", type = LogRecord.OperationType.INSERT)
    @PostMapping("/register")
    public CommonResult register(@RequestBody AimerUser user) {
        return CommonResult.success(aimerUserService.register(user));
    }

    /**
     * 逻辑删/恢复
     *
     * @param id  用户id
     * @return {@link CommonResult}
     */
    @LogRecord(des = "逻辑删/恢复", module = "user", type = LogRecord.OperationType.DELETE)
    @DeleteMapping("/logic-delete/{id}")
    public CommonResult logicDelete(@PathVariable("id") Long id) {
        return CommonResult.success(aimerUserService.logicDelete(id));
    }

    /**
     * 真实删
     *
     * @param id  用户id
     * @return {@link CommonResult}
     */
    @DeleteMapping("/real-delete/{id}")
    public CommonResult realDelete(@PathVariable("id") Long id) {
        return CommonResult.success(aimerUserService.realDelete(id));
    }

    /**
     * 登陆
     *
     * @param account   同时支持邮箱和手机号作为登陆账号
     * @param password  明文密码
     * @return {@link CommonResult}
     */
    @PostMapping("/login")
    public CommonResult login(@RequestParam("account") String account,@RequestParam("password") String password, HttpServletRequest request,HttpServletResponse response) {
        return CommonResult.success(aimerUserService.login(account, password, request, response));
    }
}
