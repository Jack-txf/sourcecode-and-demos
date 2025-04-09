package com.feng.myspring.obj1;

import org.springframework.beans.factory.annotation.Autowired;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/3/18 11:08
 * @注释 对象1
 */
public class Haha {
    @Autowired
    private Hehe hehe;

    public void say(){
        System.out.println("haha");
        hehe.say();
    }

    public Haha() {

    }

    public void eat() {
        System.out.println("haha eat");
    }
}
