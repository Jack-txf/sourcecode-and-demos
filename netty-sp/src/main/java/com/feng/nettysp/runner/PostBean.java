package com.feng.nettysp.runner;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

import javax.annotation.PostConstruct;

/**
 * @Description: 测试BeanPostProcessor的作用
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

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        return BeanPostProcessor.super.postProcessAfterInitialization(bean, beanName);
    }

    @PostConstruct
    public void init() {
        InitCode.startMethod("BeanPostProcessor接口 init");
    }
}
