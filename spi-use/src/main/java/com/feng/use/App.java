package com.feng.use;

import com.feng.use.server.UserServer;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/2/25
 */
public class App {
    public static void main(String[] args) {
        String hello = UserServer.hello("田小锋");
        System.err.println(hello);
    }
}
