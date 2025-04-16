package com.feng.springioc.aopobj;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/11 10:54
 * @注释
 */
@Component("husband")
public class AopHusband implements AopMan{

    @Autowired
    private AopWoman wife;

    @Override
    public void aopManSay() {
        System.out.println("【AOP】Husband say 哦吼");
    }
}
