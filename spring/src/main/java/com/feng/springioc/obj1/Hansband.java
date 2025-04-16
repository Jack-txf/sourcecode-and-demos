package com.feng.springioc.obj1;

import org.springframework.beans.factory.annotation.Autowired;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/9 16:24
 * @注释
 */
public class Hansband {
    @Autowired
    private Wife wife;
    public void say() {
        System.out.println("我是丈夫");
        wife.eat();
    }

    public Hansband( ) {

    }

    public void eat() {
        System.out.println("丈夫吃饭");
    }
}
