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
        // 引入其中一个
        try{
            UserService bean = context.getBean(UserService.class);
            System.err.println(bean.hello("田小锋"));
            System.err.println("====================");
        } catch (Exception e ) {
            System.err.println("不止一个UserService");
        }
    }
}
