package com.feng.nettysp.controller;

import com.feng.nettysp.common.R;
import com.feng.nettysp.controller.dto.AddFriendDTO;
import com.feng.nettysp.netty.ChannelManager;
import com.feng.nettysp.service.UserService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/5/7
 */
@RestController
@RequestMapping("/notify")
public class NotifyController {
    @Resource
    private ChannelManager channelManager;
    @Resource
    private UserService userService;

    @PostMapping("/addFriend")
    public R addFriend(@RequestBody AddFriendDTO addFriendDTO ){
        return userService.addFriend(addFriendDTO.getUid(), addFriendDTO.getTargetUid());
    }
}
