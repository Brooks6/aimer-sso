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
@RequestMapping("/geo")
public class TestController {
    @Resource
    private TestService testService;

    @GetMapping("/mapinfo")
    public String parseMapInfo(@RequestParam("path") String path){
        return testService.parseMapInfo(path);
    }

    @GetMapping("/kmz")
    public String parseKMZ(@RequestParam("path") String path){
        return testService.parseKMZ(path);
    }

    @GetMapping("/kml")
    public String parseMapKML(@RequestParam("path") String path){
        return testService.parseKML(path);
    }
}
