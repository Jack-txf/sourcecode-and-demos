package com.feng.protect.boot1.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/3/12 15:26
 * @注释 hello测试限流
 */
@RestController
@RequestMapping("/hello")
public class HelloController {

    @GetMapping("/heihei/{name}")
    @SentinelResource(value = "hello") // 这个接口被标识为一个资源
    public String hello(@PathVariable("name") String name){
        System.out.println("hello: heihei: " + name);
        return "hello," + name ;
    }
}
