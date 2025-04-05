package com.feng.nettysp.runner;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/4/5
 */

/**
 * aware 接口在 @PostConstruct 之前
 */
@Component
public class MyBeanFactoryAware implements BeanFactoryAware {
    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        InitCode.startMethod("BeanFactoryAware");
    }

    @PostConstruct
    public void init() {
        InitCode.startMethod("MyBeanFactoryAware @PostConstruct");
    }
}
