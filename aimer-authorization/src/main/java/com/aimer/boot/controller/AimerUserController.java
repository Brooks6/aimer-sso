/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 15:10
 */
package com.aimer.boot.controller;

import com.aimer.boot.service.AimerUserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AimerUserController {

    @Resource
    public AimerUserService aimerUserService;
}
