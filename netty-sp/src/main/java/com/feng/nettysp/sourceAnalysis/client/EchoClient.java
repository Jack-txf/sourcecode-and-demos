package com.feng.nettysp.sourceAnalysis.client;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.string.StringDecoder;
import io.netty.handler.codec.string.StringEncoder;
import io.netty.handler.logging.LogLevel;
import io.netty.handler.logging.LoggingHandler;

import java.util.Scanner;

/**
 * @version 1.0
 * @Author
 * @Date 2025/6/3 9:34
 * @注释
 */
public class EchoClient {
    public static void main(String[] args) {
        NioEventLoopGroup work = new NioEventLoopGroup(2);
        Bootstrap client = new Bootstrap();
        Scanner in = new Scanner(System.in);
        try {
            client.group(work)
                  .channel(NioSocketChannel.class)
                  .option(ChannelOption.TCP_NODELAY, true)
                  .handler(new ChannelInitializer<SocketChannel>() {
                      @Override
                      protected void initChannel(SocketChannel ch) throws Exception {
                          ChannelPipeline pipeline = ch.pipeline();
                          pipeline.addLast(new LoggingHandler(LogLevel.INFO));
                          pipeline.addLast(new StringDecoder());
                          pipeline.addLast(new StringEncoder());
                          pipeline.addLast(new EchoClientHandler());
                      }
                  });
            ChannelFuture future = client.connect("127.0.0.1", 8080).sync();

            // 放到另一个线程里面去给服务器发消息
            Thread thread = new Thread(new WriteThread(future, in));
            thread.start();
            thread.join();
        } catch ( Exception e ) {
             System.out.println( "netty客户端启动失败！");
        } finally {
            work.shutdownGracefully();
            in.close();
        }
    }

    private static class WriteThread implements Runnable {
        private final ChannelFuture future;
        private final Scanner in;

        public WriteThread(ChannelFuture future, Scanner in) {
            this.future = future;
            this.in = in;
        }
        @Override
        public void run() {
            String str;
            while ( true ) {
                str = in.nextLine();
                future.channel().writeAndFlush(str);
                if ( "exit".equals(str) ) {
                    System.out.println("【客户端线程】要结束了");
                    try {
                        future.channel().closeFuture().sync();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                }
            }
        }
    }
}
