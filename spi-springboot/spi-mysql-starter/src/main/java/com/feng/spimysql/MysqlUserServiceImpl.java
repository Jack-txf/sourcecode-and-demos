package com.feng.spimysql;

import com.feng.spi.UserService;

/**
 * @Description: mysql的实现
 * @Author: txf
 * @Date: 2025/2/27
 */
public class MysqlUserServiceImpl implements UserService {
    @Override
    public String hello(String name) {
        return "【SpringBoot MySQL】:" + name;
    }
}
