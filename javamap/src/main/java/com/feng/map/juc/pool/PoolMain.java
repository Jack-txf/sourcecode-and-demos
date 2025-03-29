package com.feng.map.juc.pool;

import java.util.concurrent.*;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/29
 */
public class PoolMain {
    public static void main(String[] args) {
        // ThreadPoolExecutor pool = (ThreadPoolExecutor) Executors.newFixedThreadPool(1);
        ThreadPoolExecutor pool = new ThreadPoolExecutor(1, 4, 0L,
                TimeUnit.MILLISECONDS,
                new LinkedBlockingQueue<>());

        long start = System.currentTimeMillis();
        pool.execute(() -> {
            System.out.println("execute pool创建启动线程!");
            try {
                Thread.sleep(30000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });


        Future<Integer> future = pool.submit(() -> {
            System.out.println("submit pool创建启动线程!");
            try {
                Thread.sleep(30000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            return 100;
        });

        try {
            System.out.println(future.get());
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }

        System.out.println("main线程执行时间：" + (System.currentTimeMillis() - start));

        pool.shutdown();
    }
}
