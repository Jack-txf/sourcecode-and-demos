package com.feng.nettysp.runner;

import org.springframework.stereotype.Component;
import org.springframework.web.context.ServletContextAware;

import javax.servlet.ServletContext;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/3 16:36
 * @注释
 */
@Component
public class MyServletContextAware implements ServletContextAware {
    @Override
    public void setServletContext(ServletContext servletContext) {
        InitCode.startMethod("ServletContextAware");
    }
}
