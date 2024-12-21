package com.feng.guarde;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
保护器启动类
 */
@SpringBootApplication
public class GuarderApplication {
    public static void main(String[] args) {
        System.out.println(System.getProperty("user.dir"));
        SpringApplication.run(GuarderApplication.class, args);
    }
}