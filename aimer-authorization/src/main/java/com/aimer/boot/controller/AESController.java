/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/16 10:30
 */
package com.aimer.boot.controller;

import com.aimer.boot.utils.AESUtil;
import com.aimer.boot.utils.CommonResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/aes")
public class AESController {

    /**
     * 内容加密
     *
     * @param content 加密内容
     * @return {@link CommonResult}
     */
    @GetMapping("/encrypt-with-default-key/{content}")
    public CommonResult encrypt(@PathVariable("content")String content) {
        return CommonResult.success(AESUtil.encrypt(content));
    }

    /**
     * 内容解密
     *
     * @param content 解密内容
     * @return {@link CommonResult}
     */
    @GetMapping("/decrypt-with-default-key/{content}")
    public CommonResult decrypt(@PathVariable("content")String content) {
        return CommonResult.success(AESUtil.decrypt(content));
    }
}
