package com.feng.nettysp.init;

import com.feng.nettysp.netty.NettyWebsocketServer;
import com.feng.nettysp.runner.InitCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/4/2 16:36
 * @注释 Netty启动器
 */
@Component
public class NettyStarter implements InitializingBean { // 这里实现InitializingBean接口，是为了分析springboot启动流程的，此处不必理会
    @Value("${websocket.port}")
    private int port;

    @Resource
    private NettyWebsocketServer server;

    @Override
    public void afterPropertiesSet() throws Exception {
        InitCode.startMethod("InitializingBean接口");
    }

    @PostConstruct
    public void init() {
        InitCode.startMethod("@PostConstruct");

        if ( port != 0 ) server.setPort(port);
        // 新开一个线程启动Netty服务
        //NettyServer.start();
        new Thread(server::start).start();
    }
}
