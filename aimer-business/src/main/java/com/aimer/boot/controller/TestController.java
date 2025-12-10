/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 14:48
 */
package com.aimer.boot.controller;

import com.aimer.boot.service.TestService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/business/test")
public class TestController {
    @Resource
    private TestService testService;

    @GetMapping("/test")
    public String parseMapInfo(){
        return "hello";
    }
}
