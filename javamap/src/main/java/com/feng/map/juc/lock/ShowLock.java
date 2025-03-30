package com.feng.map.juc.lock;


import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * @Description: 显式锁
 * @Author: txf
 * @Date: 2025/3/30
 */
public class ShowLock {
    static Lock lock = new ReentrantLock();
    public static void main(String[] args) {
        ShowLock demo = new ShowLock();
        for (int i = 0; i < 5; i++) {
            new Thread(demo::step).start();
        }
    }
    public void step() {step1();step2();}

    private void step1() {
        lock.lock();
        try {
            System.out.println("step1  执行中--");
            Thread.sleep(1000);
            System.out.println("step1  执行完了--");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }
    private void step2() {
        lock.lock();
        try {
            System.out.println("step2  执行中--");
            Thread.sleep(1000);
            System.out.println("step2  执行完了--");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }
}
