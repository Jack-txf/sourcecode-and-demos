package com.feng.protect.boot1.service;

import org.springframework.stereotype.Component;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/7/6
 */
@Component
public class ThreadService {

    // 有一个的线程池，调用远程服务，需要获取远程服务的结果，需要等待远程服务返回结果
    // 但是返回结果很慢，大概5秒钟，
    public void testThreadService() {

    }

    private void testLocalService() {
        System.out.println("开始执行本地服务调用");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("结束执行本地服务调用");
    }

    private void testRemoteService() {
        System.out.println("开始执行远程服务调用");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("结束执行远程服务调用");
    }
}
