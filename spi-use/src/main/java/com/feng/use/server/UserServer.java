package com.feng.use.server;

import com.feng.spi.UserService;

import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;

/**
 * @Description: 用户服务
 * @Author: txf
 * @Date: 2025/2/25
 */
public class UserServer {
    private static final List<UserService> services = new ArrayList<>();
    private static final UserServer userServer = new UserServer();

    private UserServer(){
        ServiceLoader<UserService> userServices = ServiceLoader.load(UserService.class); // 加载实现类
        for (UserService userService : userServices) {
            services.add(userService);
        }
    }

    public static String hello(String name){
        if (services.isEmpty()) {
            // System.err.println("No UserService implementation found");
            return "No UserService implementation found";
        }
        return services.get(0).hello(name);
    }
}