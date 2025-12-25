/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/12/12 16:09
 */
package com.aimer.boot.controller;

import com.aimer.boot.dal.Result;
import com.aimer.boot.service.AimerLoginService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/user")
public class AimerLoginController {

    @Resource
    private AimerLoginService aimerLoginService;

    /**
     * 用户登录
     *
     * @param params  登陆参数
     * @param request http请求体
     * @return {@link Result}
     */
    @PostMapping("/login")
    public Result login(@RequestBody Map<String, Object> params, HttpServletRequest request) {
        return aimerLoginService.login(params, request);
    }
}
