package com.feng.spiredis;

import com.feng.spi.UserService;

/**
 * @Description: Redis的实现
 * @Author: txf
 * @Date: 2025/2/27
 */
public class RedisUserServiceImpl implements UserService {
    @Override
    public String hello(String name) {
        return "【SpringBoot Redis】:" + name;
    }
}
