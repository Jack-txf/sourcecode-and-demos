package com.feng.nettysp.sourceAnalysis.server;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.codec.string.StringDecoder;
import io.netty.handler.codec.string.StringEncoder;
import io.netty.handler.logging.LogLevel;
import io.netty.handler.logging.LoggingHandler;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/6/3 9:23
 * @注释 Echo服务端
 */
public class EchoServer {
    public static void main(String[] args) {
        NioEventLoopGroup boss = new NioEventLoopGroup(1);
        NioEventLoopGroup worker = new NioEventLoopGroup(8);
        try {
            ServerBootstrap server = new ServerBootstrap();
            server.group(boss, worker)
                .channel(NioServerSocketChannel.class)
                    .option(ChannelOption.SO_BACKLOG, 1024)
                    .childHandler(new ChannelInitializer<SocketChannel>() {
                        @Override
                        protected void initChannel(SocketChannel ch) throws Exception {
                            ChannelPipeline pipeline = ch.pipeline();
                            // 添加日志处理器
                            pipeline.addLast(new LoggingHandler(LogLevel.INFO));
                            // 添加字符串编解码器
                            pipeline.addLast(new StringDecoder());
                            pipeline.addLast(new StringEncoder());
                            //  添加EchoServerHandler
                            pipeline.addLast(new EchoServerHandler());
                        }
                    });
            ChannelFuture future = server.bind(8080).sync();
            future.channel().closeFuture().sync();
        } catch ( Exception e ) {
            System.out.println( "netty服务启动失败！");
        } finally {
            boss.shutdownGracefully();
            worker.shutdownGracefully();
        }
    }
}
