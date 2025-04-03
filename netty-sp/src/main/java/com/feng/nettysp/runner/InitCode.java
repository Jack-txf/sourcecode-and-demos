package com.feng.nettysp.runner;

import lombok.extern.slf4j.Slf4j;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/4/3 16:24
 * @注释 模拟项目初始化运行的指定方法
 */
@Slf4j
public class InitCode {
    public static void startMethod( String str) {
        log.info("========================【{}】 就是这个~~~~~~~######", str);
        //System.out.println("========================【"+str+"】 就是这个~~~~~~~######");
    }
}
