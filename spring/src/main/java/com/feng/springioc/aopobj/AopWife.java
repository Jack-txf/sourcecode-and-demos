package com.feng.springioc.aopobj;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/11 10:54
 * @注释
 */
@Component("wife")
public class AopWife implements AopWoman{
    @Autowired
    private AopMan husband;

    @Override
    public void aopWomanSay() {
        System.out.println("【Aop】Wife say 哈哈");
        husband.aopManSay();
    }
}
