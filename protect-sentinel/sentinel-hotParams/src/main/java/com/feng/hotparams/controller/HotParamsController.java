package com.feng.hotparams.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * @version 1.0
 * @Author
 * @Date 2025/7/8 17:46
 * @注释
 */
@RestController
@RequestMapping("/hotParams")
public class HotParamsController {
    @GetMapping("/get")
    @SentinelResource(value = "hotResource", fallback = "getRequestFallBack")
    public String get(@RequestParam("userId") String userId, @RequestParam("goodsId") String goodsId) {
        System.out.println("userId:" + userId + " goodsId:" + goodsId);
        return "success";
    }

    @PostMapping("/post")
    @SentinelResource(value = "postRequest", fallback = "postRequestFallBack")
    public String post(@RequestBody Map<String, String> params) {
        params.forEach((k, v) -> System.out.println(k + ":" + v));
        return "success";
    }

    public String getRequestFallBack(String userId, String goodsId) {
        System.out.println("goodsId参数过于火爆了!!!");
        return "fallback";
    }
}
