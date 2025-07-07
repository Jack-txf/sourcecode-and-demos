package com.feng.protect.boot1.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

/**
 * @version 1.0
 * @Author
 * @Date 2025/7/7 13:20
 * @注释
 */
@RestController
@RequestMapping("/nacos")
public class NacosDatasourceController {

    // 测试流控
    @RequestMapping("/testFlow")
    @SentinelResource(value = "testFlow", fallback = "testFallback")
    public String testFlow() {
        return "testFlow";
    }

    // 测试熔断
    @RequestMapping("/testDegrade")
    @SentinelResource(value = "testDegrade", fallback = "testFallback")
    public String testDegrade() {
        Random random = new Random();
        boolean b = random.nextBoolean();
        if (b) {
            throw new RuntimeException("触发熔断");
        }
        return "testDegrade";
    }

    public String testFallback(Throwable e) {
        System.out.println("降级了 " + e.getMessage());
        return "访问这么频繁吗？？";
    }
}
