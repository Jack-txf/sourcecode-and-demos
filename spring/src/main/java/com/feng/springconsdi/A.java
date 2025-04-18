package com.feng.springconsdi;

import org.springframework.stereotype.Component;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/18 16:27
 * @注释
 */
@Component
public class A {

    private B b;
    private C c;

    public A( B b, C c ) {
        this.b = b;
        this.c = c;
        System.out.println("A");
    }

    public void test() {
        System.out.println("A.test:");
        b.haha();
    }
}
