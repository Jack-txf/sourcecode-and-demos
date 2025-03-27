package com.feng.map.juc;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/27
 */
public class MyThread1 extends Thread {
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + ": hello world");
    }
}
