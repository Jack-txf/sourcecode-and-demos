package com.feng.nettysp.netty;

import com.feng.nettysp.netty.handler.DemoStringInboundHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.socket.nio.NioSocketChannel;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/4/2 17:04
 * @注释 netty初始化
 */
public class NettyInitializer extends ChannelInitializer<NioSocketChannel> {

    @Override
    protected void initChannel(NioSocketChannel channel) throws Exception {
        channel.pipeline().addLast(new DemoStringInboundHandler());
    }
}
