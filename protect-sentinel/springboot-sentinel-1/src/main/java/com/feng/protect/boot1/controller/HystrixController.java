package com.feng.protect.boot1.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * @Description: 熔断降级
 * @Author: txf
 * @Date: 2025/7/6
 */
@RestController
@RequestMapping("/hystrix")
public class HystrixController {
    public static final AtomicInteger count = new AtomicInteger(1);
    @RequestMapping("/test")
    @SentinelResource(value = "hystrix", fallback = "testFallback")
    public String test() {
        if ( count.get() <= 2 ) {
            count.incrementAndGet();
            throw new RuntimeException();
        }
        count.incrementAndGet();
        return "hello world";
    }

    public String testFallback(Throwable e) {
        System.out.println("降级了");
        return "降级了";
    }

}
