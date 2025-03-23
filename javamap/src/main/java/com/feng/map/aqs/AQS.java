package com.feng.map.aqs;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.AbstractQueuedSynchronizer;
import java.util.concurrent.locks.ReentrantLock;

/**
 * @version 1.0
 * @Author
 * @Date 2025/3/21 14:13
 * @注释
 */
public class AQS {
    public static void main(String[] args) {
        // AbstractQueuedSynchronizer
        ReentrantLock lock = new ReentrantLock();
        AtomicInteger atomicInteger = new AtomicInteger();
    }
}
