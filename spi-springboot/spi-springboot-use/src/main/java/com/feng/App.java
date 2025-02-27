package com.feng;

import com.feng.spi.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/2/27
 */
@SpringBootApplication
public class App {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(App.class, args);
        UserService bean = context.getBean(UserService.class);
        System.out.println(bean.hello("txf"));
    }
}
