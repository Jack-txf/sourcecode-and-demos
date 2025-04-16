package com.feng.springioc.event;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/4/15
 */
@Component(value = "helloEventPublisher")
public class HelloEventPublisher {
    @Autowired
    private ApplicationEventPublisher publisher;

    public void publishEvent(String msg) {
        HelloEvent event = new HelloEvent(this, msg);
        publisher.publishEvent(event);
    }
}
