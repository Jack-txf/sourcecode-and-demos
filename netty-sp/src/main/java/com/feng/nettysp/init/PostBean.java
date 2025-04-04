package com.feng.nettysp.init;

import com.feng.nettysp.runner.InitCode;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/4/4
 */
// @Component
public class PostBean implements BeanPostProcessor {
    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        InitCode.startMethod("BeanPostProcessor接口 BeforeInitialization");
        return bean;
    }

    @PostConstruct
    public void init() {
        InitCode.startMethod("BeanPostProcessor接口 init");
    }
}
