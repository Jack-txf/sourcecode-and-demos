package com.feng.impl;

import com.feng.spi.UserService;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/2/27 13:36
 * @注释 redis
 */
public class RedisUserImpl implements UserService {
    @Override
    public String hello(String name) {
        return "【Redis】 " + name;
    }
}
