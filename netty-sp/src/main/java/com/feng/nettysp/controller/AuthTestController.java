package com.feng.nettysp.controller;

import com.feng.nettysp.common.R;
import com.feng.nettysp.entity.User;
import com.feng.nettysp.init.UserDatas;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/5/4
 */
@RestController
@RequestMapping("/auth")
public class AuthTestController {
    @Resource
    private UserDatas userDatas;

    @GetMapping("/login")
    public R test(@RequestParam("uid") String uid ) {
        User userById = userDatas.getUserById(uid);
        if (userById == null) {
            return R.fail("用户不存在");
        } else {
            boolean logined = userDatas.loginUser(uid);
            if (!logined) return R.fail("用户已登录");
        }
        return R.success().put("user", userById);
    }

    @GetMapping("/logout")
    public R logout(@RequestParam("uid") String uid ) {
        User userById = userDatas.getUserById(uid);
        if (userById == null) {
            return R.fail("用户不存在");
        } else {
            boolean logouted = userDatas.logoutUser(uid);
            if (!logouted) return R.fail("用户已登出");
        }
        return R.success().put("user", userById);
    }
}
