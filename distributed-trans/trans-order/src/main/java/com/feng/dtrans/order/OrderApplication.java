package com.feng.dtrans.order;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @Description: ${Description}
 * @Author: txf
 * @Date: 2025/3/9
 */

@SpringBootApplication
@MapperScan("com.feng.dtrans.order")
public class OrderApplication {
    public static void main(String[] args) {
        SpringApplication.run(OrderApplication.class, args);
    }
}