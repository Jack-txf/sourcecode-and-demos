package com.feng.trans.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feng.trans.entity.User;

/**
 * (User)表服务接口
 *
 * @author makejava
 * @since 2025-01-21 15:21:50
 */
public interface UserService extends IService<User> {
    void updateByUserId(Integer uid);

    void updateByUserId1(Integer uid);
}

