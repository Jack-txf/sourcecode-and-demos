package com.feng.map.juc.lock;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/30
 */
public class Son extends Father{
    public void syncSon() {
        super.method1(); // 调用的子类的同步方法
    }
    public void syncSon1() {
        super.method1();
    }
    public void method1() { // 重写了，但是synchronized并不会继承过来
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Son method1");
    }

    public void sonHaha() { method1(); }
    public void sonHehe() { method1(); }

    public static void main(String[] args) {
        Son son = new Son();
        // new Thread(son::syncSon).start();
        // new Thread(son::syncSon1).start(); // 会互斥
        new Thread(son::sonHaha).start();
        new Thread(son::sonHehe).start(); // 不会

    }
}
