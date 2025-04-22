package com.feng.importCase;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.stereotype.Component;

import javax.annotation.PreDestroy;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/4/22
 */
@Component
public class DestoryBeanDemo implements DisposableBean {
    @Override
    public void destroy() throws Exception {
        System.out.println("【DisposableBean 接口】 销毁");
    }

    @PreDestroy
    public void preDestroy(){
        System.out.println("【@PreDestroy 注解】 销毁");
    }
}
