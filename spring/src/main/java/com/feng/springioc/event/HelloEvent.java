package com.feng.springioc.event;

import org.springframework.context.ApplicationEvent;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/4/15
 */
public class HelloEvent extends ApplicationEvent {

    private String message;

    public HelloEvent(Object source, String message) {
        super(source);
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
