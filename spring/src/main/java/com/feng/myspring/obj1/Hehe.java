package com.feng.myspring.obj1;

import org.springframework.beans.factory.annotation.Autowired;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/9 16:24
 * @注释
 */
public class Hehe {
    @Autowired
    private Haha haha;
    public void say() {
        System.out.println("hehe");
        haha.eat();
    }

    public Hehe( ) {

    }
}
