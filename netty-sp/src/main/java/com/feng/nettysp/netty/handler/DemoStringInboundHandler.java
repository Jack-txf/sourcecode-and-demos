package com.feng.nettysp.netty.handler;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/2 17:09
 * @注释
 */
public class DemoStringInboundHandler extends SimpleChannelInboundHandler<String> {
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, String s) throws Exception {
        System.out.println("【服务端收到客户端】：" + s);
        ctx.writeAndFlush("你要干啥？");
    }
}
