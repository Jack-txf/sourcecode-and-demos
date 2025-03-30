package com.feng.map.juc.lock;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/30
 */
public class Father {
    public synchronized void method1(){
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Father method1");
    }
}
