package com.feng.protect.boot1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/3/12 15:18
 * @注释 应用一
 */
@SpringBootApplication
public class Application1 {
    public static void main(String[] args) {
        //String appName = "application-123456";
        //String dashboard = "http://localhost:8888";
        //
        //System.setProperty("csp.sentinel.dashboard.server",dashboard);
        //System.setProperty("csp.sentinel.app.name",appName);
        SpringApplication.run(Application1.class, args);
    }
}

//@SpringBootApplication
//@EnableDiscoveryClient
//public class GatewayServiceApplication {
//
//    public static void main(String[] args) {
//        System.setProperty("csp.sentinel.dashboard.server","localhost:8080");
//        System.setProperty("csp.sentinel.app.name","gateway-service");
//        SpringApplication.run(GatewayServiceApplication.class, args);
//    }
//
//}

