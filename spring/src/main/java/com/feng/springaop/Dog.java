package com.feng.springaop;

import org.springframework.stereotype.Component;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/4/16
 */
@Component("dog")
public class Dog {
    public Dog() {
    }

    public void wangwang() {
        System.out.println("wangwang --- 狗");
    }

    public void noWangwang2() {
        System.out.println("汪汪~~~~~~~");
    }

}
