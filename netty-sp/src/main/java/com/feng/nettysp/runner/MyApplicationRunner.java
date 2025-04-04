package com.feng.nettysp.runner;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/4/4
 */
@Component
@Order(5)
public class MyApplicationRunner implements ApplicationRunner {
    @Override
    public void run(ApplicationArguments args) throws Exception {
        InitCode.startMethod("ApplicationRunner");
    }
}
