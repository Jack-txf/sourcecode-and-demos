package com.feng.spimysql;

import com.feng.spi.UserService;
import org.springframework.stereotype.Service;

/**
 * @Description: mysql的实现
 * @Author: txf
 * @Date: 2025/2/27
 */
@Service("mysqlUserService")
public class MysqlUserServiceImpl implements UserService {
    @Override
    public String hello(String name) {
        return "【SpringBoot MySQL】:" + name;
    }
}
