package com.feng.myspring.config;

import com.feng.myspring.obj1.Hansband;
import com.feng.myspring.obj1.Wife;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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
