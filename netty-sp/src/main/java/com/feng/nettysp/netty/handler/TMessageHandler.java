package com.feng.nettysp.netty.handler;

import com.feng.nettysp.netty.TMessage;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/2 17:09
 * @注释
 */
public class TMessageHandler extends SimpleChannelInboundHandler<TMessage> {
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, TMessage tMessage) throws Exception {
        System.out.println("【服务端收到客户端】：" + tMessage);

        // 写回试一下 ok的
        ctx.writeAndFlush(tMessage);
    }
}
