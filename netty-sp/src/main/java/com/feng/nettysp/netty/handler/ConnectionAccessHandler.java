package com.feng.nettysp.netty.handler;

import com.feng.nettysp.netty.ChannelAttributeKeys;
import com.feng.nettysp.netty.ChannelManager;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.util.Attribute;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/5/5
 */
@Slf4j
public class ConnectionAccessHandler extends ChannelInboundHandlerAdapter {
    private final ChannelManager channelManager;
    public ConnectionAccessHandler(ChannelManager channelManager) {
        this.channelManager = channelManager;
    }
    //@Override
    //public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
    //    Attribute<String> attr = ctx.channel().attr(ChannelAttributeKeys.USER_ID);
    //    String uid = attr.get();
    //    if (uid != null) {
    //        log.info("用户 {} 连接上了！", uid);
    //        channelManager.addUserChannel(uid, ctx.channel());
    //    }
    //    super.channelRead(ctx, msg);
    //}

    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        log.info("连接断开了： {}", ctx.channel().remoteAddress());
        channelManager.removeUserChannel(ctx.channel());
        super.channelInactive(ctx);
    }
}
