package com.feng.springaop;

import org.springframework.stereotype.Component;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/17 9:50
 * @注释
 */
@Component
public class Cat {
    public Cat() {

    }

    public void miaomiao() {
        System.out.println("猫 喵喵");
    }
}
