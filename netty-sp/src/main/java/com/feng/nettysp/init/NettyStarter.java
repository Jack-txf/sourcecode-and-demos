package com.feng.nettysp.init;

import com.feng.nettysp.netty.NettyWebsocketServer;
import com.feng.nettysp.runner.InitCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/4/2 16:36
 * @注释 Netty启动器
 */
@Component
public class NettyStarter implements InitializingBean {
    // @Override
    // public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
    //     InitCode.startMethod("BeanPostProcessor接口 BeforeInitialization");
    //     return BeanPostProcessor.super.postProcessBeforeInitialization(bean, beanName);
    // }
    //
    // @Override
    // public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
    //     InitCode.startMethod("BeanPostProcessor接口 AfterInitialization");
    //     return BeanPostProcessor.super.postProcessAfterInitialization(bean, beanName);
    // }

    @Override
    public void afterPropertiesSet() throws Exception {
        InitCode.startMethod("InitializingBean接口");
    }

    @PostConstruct
    public void init() {
        InitCode.startMethod("@PostConstruct");

        NettyWebsocketServer server = NettyWebsocketServer.getInstance();
        // 新开一个线程启动Netty服务
        //NettyServer.start();
        new Thread(server::start)
                .start();
    }
}
