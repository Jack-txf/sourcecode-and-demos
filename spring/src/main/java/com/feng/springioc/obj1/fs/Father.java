package com.feng.springioc.obj1.fs;

import org.springframework.context.annotation.Bean;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/11 10:36
 * @注释
 */
public class Father {
    @Bean
    public Dog dog() {
       return new Dog();
    }
}
