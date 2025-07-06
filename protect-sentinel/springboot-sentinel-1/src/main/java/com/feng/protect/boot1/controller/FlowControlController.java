package com.feng.protect.boot1.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.feng.protect.boot1.blockhandler.HelloBlockHandler;
import com.feng.protect.boot1.service.ThreadService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/3/12 15:26
 * @注释 hello测试限流
 */
@RestController
@RequestMapping("/hello")
public class FlowControlController {
    @Resource
    private ThreadService threadService;

    @GetMapping("/heihei/{name}")
    @SentinelResource(value = "hello", blockHandlerClass = {HelloBlockHandler.class}, blockHandler = "helloBlockHandler") // 这个接口被标识为一个资源
    public String hello(@PathVariable("name") String name){
        System.out.println("hello: heihei: " + name);
        return "hello," + name ;
    }

    /*
    fallback：fallback 函数名称，可选项，用于在抛出异常的时候提供 fallback 处理逻辑。fallback 函数可以针对所有类型的异常（除了 exceptionsToIgnore 里面排除掉的异常类型）进行处理。

    fallback 函数签名和位置要求：
    返回值类型必须与原函数返回值类型一致；
    方法参数列表需要和原函数一致，或者可以额外多一个 Throwable 类型的参数用于接收对应的异常。

    fallback 函数默认需要和原方法在同一个类中。
    若希望使用其他类的函数，则可以指定 fallbackClass 为对应的类的 Class 对象，注意对应的函数必需为 static 函数，否则无法解析。
    defaultFallback（since 1.6.0）：默认的 fallback 函数名称，可选项，通常用于通用的 fallback 逻辑（即可以用于很多服务或方法）。默认 fallback 函数可以针对所以类型的异常（除了 exceptionsToIgnore 里面排除掉的异常类型）进行处理。
    若同时配置了 fallback 和 defaultFallback，则只有 fallback 会生效。

    defaultFallback 函数签名要求：
    返回值类型必须与原函数返回值类型一致；
    方法参数列表需要为空，或者可以额外多一个 Throwable 类型的参数用于接收对应的异常。

    defaultFallback 函数默认需要和原方法在同一个类中。若希望使用其他类的函数，则可以指定 fallbackClass 为对应的类的 Class 对象，注意对应的函数必需为 static 函数，否则无法解析。
     */
    // 测试【排队等待】的流控规则
    @GetMapping("/haha/{name}")
    @SentinelResource(value = "haha", fallback = "hahaFallBack")
    public String haha(@PathVariable("name") String name){
        System.out.println("hello: haha: " + name);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return "hello," + name ;
    }

    private String hahaFallBack(String name , Throwable e){
        System.out.println("haha: " + e.getMessage());
        return "haha: 被限流了：" + name;
    }


    // 测试【线程数】的流控规则
    @GetMapping("/thread/{name}")
    public String thread(@PathVariable("name") String name){
        System.out.println("hello: thread: " + name);
        threadService.testThreadService();
        return "hello," + name ;
    }

}
