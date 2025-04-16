package com.feng.springioc.obj1;

import org.springframework.beans.factory.annotation.Autowired;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/3/18 11:08
 * @注释 对象1
 */
public class Wife {
    @Autowired
    private Hansband hansband;

    public void say(){
        System.out.println("我是妻子");
        hansband.eat();
    }

    public Wife() {

    }

    public void eat() {
        System.out.println("妻子吃饭");
    }
}
