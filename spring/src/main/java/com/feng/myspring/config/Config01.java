package com.feng.myspring.config;

import com.feng.myspring.obj1.Haha;
import com.feng.myspring.obj1.Hehe;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @version 1.0
 * @Author
 * @Date 2025/3/18 11:11
 * @注释
 */
@Configuration
public class Config01 {

    @Bean
    public Haha haha(){
        return new Haha();
    }

    @Bean
    public Hehe hehe(){
        return new Hehe();
    }
}
