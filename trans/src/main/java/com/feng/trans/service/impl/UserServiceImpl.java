package com.feng.trans.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feng.trans.dao.UserDao;
import com.feng.trans.entity.User;
import com.feng.trans.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;

import javax.annotation.Resource;

/**
 * (User)表服务实现类
 *
 * @author makejava
 * @since 2025-01-21 15:21:50
 */
@Service("userService")
public class UserServiceImpl extends ServiceImpl<UserDao, User> implements UserService {
    @Resource
    private UserDao userDao;
    @Resource
    private TransactionTemplate transactionTemplate;

    @Override
    @Transactional
    public void updateByUserId(Integer uid) {
        User user = userDao.selectById(uid);
        user.setName(user.getName() + "t");
        userDao.updateById(user);
        throw new RuntimeException("抛出异常额~~~不同类中");
    }

    @Override
    public void updateByUserId1(Integer uid) {
        transactionTemplate.execute((status)->{
            try {
                User user = userDao.selectById(uid);
                user.setName(user.getName() + "t");
                userDao.updateById(user);
                int i = 1 / 0;
            } catch (Exception e) {
                status.setRollbackOnly();
            }
            return null;
        });
    }


}

