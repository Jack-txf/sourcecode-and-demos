package com.feng.myspring.event;

import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/4/15
 */
//基于接口（同步监听）
// @Component
public class InterfaceHelloEventListener implements ApplicationListener<HelloEvent> {
    @Override
    public void onApplicationEvent(HelloEvent event) {
        System.out.println("【基于接口的方式-listener】" + event.getMessage());
    }
}
