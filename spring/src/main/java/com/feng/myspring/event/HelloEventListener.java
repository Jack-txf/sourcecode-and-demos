package com.feng.myspring.event;

import org.springframework.context.ApplicationEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/4/15
 */
// 基于注解（支持异步+条件）
@Component
public class HelloEventListener {

    // @Async
    // @EventListener
    public void handleEvent(HelloEvent helloEvent) {
        System.out.println("【(异步方式)事件监听到了：】" + helloEvent.getMessage());
        try {
            Thread.sleep(1000);
            System.out.println("【(异步方式)事件监听结束了】");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    // 条件监听（仅处理特定用户）
    @EventListener(condition = "#event.message.endsWith('-VIP')")
    public void vipNotification(HelloEvent event) {
        System.out.println("VIP事件 " + event.getMessage() );
    }
}
