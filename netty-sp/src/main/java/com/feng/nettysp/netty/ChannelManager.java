package com.feng.nettysp.netty;

import io.netty.channel.Channel;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;

/**
 * @Description: netty_channel管理器
 * @Author: txf
 * @Date: 2025/5/5
 */
@Component
public class ChannelManager {
    private ConcurrentHashMap<String, Channel> userChannels = new ConcurrentHashMap<>();

    // 1.用户登录
    public boolean addUserChannel(String userId, Channel channel) {
        if (userChannels.containsKey(userId)) // 已经连接过了
            return false;
        userChannels.put(userId, channel);
        return true;
    }

    // 2.得到用户的channel
    public Channel getUserChannel(String userId) {
        return userChannels.get(userId);
    }

    // 3.用户退出连接
    public void removeUserChannel(String userId) {
        Channel channel = userChannels.remove(userId);
        if (channel != null) channel.close(); // 关闭
    }
}
