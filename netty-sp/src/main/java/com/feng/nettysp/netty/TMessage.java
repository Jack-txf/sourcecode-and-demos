package com.feng.nettysp.netty;

import com.feng.nettysp.entity.User;
import com.feng.nettysp.myenum.MsgType;
import com.feng.nettysp.utils.IdGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * @Description: 消息类
 * @Author: txf
 * @Date: 2025/5/4
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TMessage implements Serializable {
    private static final long serialVersionUID = 1L;

    public static TMessage buildAddFriendMsg(User u1, User targetUser) {
        TMessage tMessage = new TMessage();
        tMessage.setFrom("system");
        tMessage.setType(MsgType.SYSTEM.getType());
        tMessage.setContent(u1.getName() + " 请求添加你为好友");
        tMessage.setTo(Collections.singletonList(targetUser.getUid()));
        tMessage.setTime(System.currentTimeMillis());
        tMessage.setMsgId(IdGenerator.nextId() + "");
        return tMessage;
    }

    public TMessage( String systemMsg ) {
        this.type = MsgType.SYSTEM.getType();
        this.from = "system";
        this.content = systemMsg;
        this.time = System.currentTimeMillis();
        this.msgId = IdGenerator.nextId() + "";
    }
    public static TMessage ServerAck( String msgId ) {
        TMessage m = new TMessage();
        m.setType(MsgType.ACK.getType());
        m.setMsgId(msgId);
        return m;
    }

    private String msgId; // 消息id ,全局唯一【 如果是ACK,客户端会回传消息的ID】
    private String type; // 消息类型 1:系统消息 2:聊天消息
    private String from; // 消息发送者的id[ 如果是用户就是用户ID,如果是系统消息,那么就是"system" ]
    private List<String> to; // 消息接收者的id
    private Long time; // 消息发送的时间戳
    // 如果是聊天消息-------------------------------------
    private String content; // 消息内容 --- 【聊天消息】
    // 如果是系统消息-------------------------------------

}
