package com.feng.map.cas;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * @version 1.0
 * @Author
 * @Date 2025/3/21 14:13
 * @注释
 */
public class CAS {
    public static void main(String[] args) {
        testAtomicInteger();
    }

    private static void testAtomicInteger() {
        AtomicInteger atomicInteger = new AtomicInteger(1);
        atomicInteger.getAndSet(20);
        atomicInteger.incrementAndGet();
        System.out.println(atomicInteger.get());
    }
}
