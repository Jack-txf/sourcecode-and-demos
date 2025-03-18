package com.feng.config;

import com.feng.obj1.Haha;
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
}
