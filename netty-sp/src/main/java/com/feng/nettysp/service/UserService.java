package com.feng.nettysp.service;

import com.feng.nettysp.common.R;
import com.feng.nettysp.init.UserDatas;
import com.feng.nettysp.netty.ChannelManager;
import com.feng.nettysp.netty.TMessage;
import io.netty.channel.Channel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/5/7
 */
@Service
@Slf4j
public class UserService {
    @Resource
    private ChannelManager channelManager;
    @Resource
    private UserDatas userDatas;

    public R addFriend(String uid, String targetUid) {
        // 1.添加到数据库 --- 这里就略去了
        log.info("添加数据库~~");
        // 2.看看他在不在线
        Channel channel = channelManager.getUserChannel(targetUid);
        if ( channel != null ) { // 说明他在线
            // 构建一个系统消息
            log.info("用户{}目前在线， 可以发送消息", targetUid);
            TMessage tMessage = TMessage.buildAddFriendMsg(userDatas.getUserById(uid), userDatas.getUserById(targetUid));
            channel.writeAndFlush(tMessage);
        } else { // 说明不在线
            log.info("用户{}目前 不在线", targetUid);
        }
        return R.success("发送好友申请成功!");
    }


}
