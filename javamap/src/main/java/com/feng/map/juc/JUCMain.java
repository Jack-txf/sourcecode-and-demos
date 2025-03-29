package com.feng.map.juc;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/27
 */
public class JUCMain {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        // new MyThread1().start();
        // new Thread(new Runnable1()).start();

        FutureTask<String> task = new FutureTask<>(new MyCall());
        new Thread(task).start();
        System.out.println(task.get());
    }
}
