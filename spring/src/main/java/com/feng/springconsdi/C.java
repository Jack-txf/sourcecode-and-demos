package com.feng.springconsdi;

import org.springframework.stereotype.Component;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/18 16:49
 * @注释
 */
@Component
public class C {
    public C() {
        System.out.println("C 构造器");
    }
    public void test() {
        System.out.println("C test");
    }
}
