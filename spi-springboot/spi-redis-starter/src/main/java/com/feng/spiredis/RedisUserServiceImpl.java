package com.feng.spiredis;

import com.feng.spi.UserService;
import org.springframework.stereotype.Service;

/**
 * @Description: Redis的实现
 * @Author: txf
 * @Date: 2025/2/27
 */
@Service("redisUserService")
public class RedisUserServiceImpl implements UserService {
    @Override
    public String hello(String name) {
        return "【SpringBoot Redis】:" + name;
    }
}
