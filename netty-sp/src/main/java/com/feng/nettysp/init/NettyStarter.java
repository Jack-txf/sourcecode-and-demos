package com.feng.nettysp.init;

import com.feng.nettysp.netty.NettyWebsocketServer;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/4/2 16:36
 * @注释 Netty启动器
 */
@Component
public class NettyStarter {

    @PostConstruct
    public void init() {
        NettyWebsocketServer server = NettyWebsocketServer.getInstance();
        // 新开一个线程启动Netty服务
        //NettyServer.start();
        new Thread(server::start)
                .start();
    }
}
