package com.feng.nettysp.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/4/4
 */
@Component
@Order(5)
public class MyCommandLineRunner implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        InitCode.startMethod("CommandLineRunner");
    }
}
