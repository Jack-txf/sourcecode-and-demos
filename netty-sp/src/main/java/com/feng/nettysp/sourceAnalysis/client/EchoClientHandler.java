package com.feng.nettysp.sourceAnalysis.client;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;

/**
 * @version 1.0
 * @Author
 * @Date 2025/6/3 9:41
 * @注释
 */
public class EchoClientHandler extends ChannelInboundHandlerAdapter {
    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
        System.out.println( "【收到来自服务端】：" + msg);
    }
}
