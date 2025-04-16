package com.feng.springioc.config;

import com.feng.springioc.obj1.Hansband;
import com.feng.springioc.obj1.Wife;
import org.springframework.context.annotation.Bean;

/**
 * @version 1.0
 * @Author
 * @Date 2025/3/18 11:11
 * @注释
 */
// 没有aop的循环依赖分析
//@Configuration
public class Config01 {

    @Bean
    public Hansband hansband(){
        return new Hansband();
    }

    @Bean
    public Wife wife(){
        return new Wife();
    }
}
