package com.feng.dtrans.ship;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Add a spring.config.import=nacos: property to your configuration.
 * 	If configuration is not required add spring.config.import=optional:nacos: instead.
 * 	To disable this check, set spring.cloud.nacos.config.import-check.enabled=false.
 *
 * 	在SpringCloud 2020.* 版本把bootstrap禁用了，导致在读取文件的时候读取不到而报错，所以只要把bootstrap重新导入进来就会生效了。
 * 	1. spring.cloud.nacos.config.import-check.enabled=false
 * 	2. 导入依赖spring-cloud-starter-bootstrap
 */
@SpringBootApplication
@MapperScan("com.feng.dtrans.ship.dao")
@EnableFeignClients(basePackages = "com.feng.dtrans")
public class ShipApplication {
    public static void main(String[] args) {
        SpringApplication.run(ShipApplication.class, args);
    }
}