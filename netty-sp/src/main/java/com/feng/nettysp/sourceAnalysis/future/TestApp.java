package com.feng.nettysp.sourceAnalysis.future;

import io.netty.channel.DefaultEventLoop;
import io.netty.channel.DefaultFileRegion;
import io.netty.util.concurrent.DefaultPromise;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.ExecutionException;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/6/4
 */
@Slf4j
public class TestApp {
    public static void main(String[] args) throws Exception {
        // test1();
        test2();
    }
    public static void test1() throws ExecutionException, InterruptedException {
        DefaultEventLoop eventExecutors = new DefaultEventLoop();
        DefaultPromise<Integer> promise = new DefaultPromise<>(eventExecutors);

        eventExecutors.execute(()->{
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            log.info("set success, {}",10);
            promise.setSuccess(10);
        });

        log.info("start...");
        log.info("{}",promise.getNow()); // 还没有结果
        log.info("{}",promise.get());

        eventExecutors.shutdownGracefully();
    }

    public static void test2() throws InterruptedException {
        DefaultEventLoop eventExecutors = new DefaultEventLoop();
        DefaultPromise<Integer> promise = new DefaultPromise<>(eventExecutors);
        // 设置回调，异步接收结果
        promise.addListener(future -> {
            // 这里的 future 就是上面的 promise
            log.debug("结果 {}",future.getNow());
        });
        // 等待 1000 后设置成功结果
        eventExecutors.execute(()->{
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            log.debug("set success, {}",10);
            promise.setSuccess(10);
        });

        log.debug("start...");
        eventExecutors.shutdownGracefully();
    }
}
