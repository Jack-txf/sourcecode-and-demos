package com.feng.springCaseAnalysis.service;

import com.feng.springCaseAnalysis.entity.User;
import com.feng.springCaseAnalysis.mapper.UserMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/21 10:53
 * @注释
 */
@Service
public class UserService {
    @Resource
    private UserMapper userMapper;

    @Transactional
    public void insertUser() {
        userMapper.insert(new User(null, "张三", new BigDecimal(100)));
        System.out.println("================业务操作--执行插入");
        //throw new RuntimeException("插入用户失败");
    }
}
