package com.feng.map.juc.lock;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/30
 */
public class SynchronizedTest {
    public static void main(String[] args) {
        SynchronizedTest lock1 = new SynchronizedTest();
        new Thread(lock1::test).start();
        new Thread(lock1::test2).start();
        new Thread(lock1::testStatic).start();
        new Thread(SynchronizedTest::testStatic1).start();
        new Thread(lock1::testFs).start();
    }
    public static synchronized void testStatic1() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("testStaticMethod()");
    }
    public void testStatic() {
        synchronized (SynchronizedTest.class){
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("testStatic()");
        }
    }

    public void test(){
        synchronized (this){
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("test()");
        }
    }

    public synchronized void test2(){
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("test2()");
    }

    public void testFs(){
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("testFs()");
    }
}
