package com.feng.nettysp.sourceAnalysis.server;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;

/**
 * @version 1.0
 * @Author
 * @Date 2025/6/3 9:31
 * @注释
 */
public class EchoServerHandler extends ChannelInboundHandlerAdapter {
    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
        System.out.println("【收到来自客户端】：" + msg);
        if ( msg.toString().equals("exit")) {
            ctx.channel().close();
        }
        else ctx.channel().writeAndFlush(msg); // 写回客户端
    }
}
