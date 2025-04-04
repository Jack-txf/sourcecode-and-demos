package com.feng.nettysp.runner;

import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/4/4
 */
@Component
public class MyEventListener {
    @EventListener
    public void onApplicationEvent(ContextRefreshedEvent event) {
        InitCode.startMethod("EventListener");
    }
}
