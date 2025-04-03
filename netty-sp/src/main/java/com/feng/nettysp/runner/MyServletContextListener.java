package com.feng.nettysp.runner;

import org.springframework.stereotype.Component;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/3 16:34
 * @注释
 */
@Component
public class MyServletContextListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        InitCode.startMethod("ServletContextListener");
    }
}
