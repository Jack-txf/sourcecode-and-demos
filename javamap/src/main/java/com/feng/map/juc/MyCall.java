package com.feng.map.juc;

import java.util.concurrent.Callable;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/29
 */
public class MyCall implements Callable<String> {
    @Override
    public String call() throws Exception {
        Thread.sleep(2000);
        return "Hello Callable";
    }
}
