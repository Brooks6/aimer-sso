/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/28 11:37
 */
package com.aimer.boot.controller;

import com.aimer.boot.service.AimerLoginLogService;
import com.aimer.boot.utils.CommonResult;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/loginlog")
public class AimerLoginLogController {

    @Resource
    AimerLoginLogService aimerLoginLogService;

    /**
     * 清空全部登陆日志
     *
     * @return {@link CommonResult}
     */
    @DeleteMapping("/delete-all")
    public CommonResult deleteAll() {
        return CommonResult.success(aimerLoginLogService.deleteAllLoginLog());
    }
}
