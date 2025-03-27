package com.feng.map.juc;

import java.util.concurrent.Callable;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/27
 */
public class JUCMain {
    public static void main(String[] args) {
        // new MyThread1().start();
        new Thread(new Runnable1()).start();
    }
}
