package com.feng.nettysp.client;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.string.StringDecoder;
import io.netty.handler.codec.string.StringEncoder;

import java.util.Scanner;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/7 11:23
 * @注释
 */
public class NettyClientTest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        Bootstrap bootstrap = new Bootstrap();
        NioEventLoopGroup work = new NioEventLoopGroup();
        try {
            Bootstrap client = bootstrap.group(work)
                    .channel(NioSocketChannel.class)
                    .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 3000)
                    .handler(new ChannelInitializer<NioSocketChannel>() {
                        @Override
                        protected void initChannel(NioSocketChannel channel) throws Exception {
                            channel.pipeline().addLast(new StringEncoder());
                            channel.pipeline().addLast(new StringDecoder());
                            channel.pipeline().addLast(new NettyClientHandler());
                        }
                    });
            ChannelFuture future = client.connect("127.0.0.1", 19999).sync();

            while ( true ) {
                System.out.print("您想说的：_ ");
                String s = in.nextLine();
                if ( "exit".equals(s) ) {
                    break;
                }
                future.channel().writeAndFlush("你好，我是客户端, 我说：" + s);
            }

            future.channel().close().sync();

        } catch ( Exception e ) {
            System.out.println("netty客户端启动失败！");
        } finally {
            work.shutdownGracefully();
            in.close();
        }

    }
}
