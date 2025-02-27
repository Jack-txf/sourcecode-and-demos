package com.feng.impl;

import com.feng.spi.UserService;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/2/25
 */
public class MysqlUserImpl implements UserService {
    @Override
    public String hello(String name) {
        return "【MySQL】:" + name;
    }
}
