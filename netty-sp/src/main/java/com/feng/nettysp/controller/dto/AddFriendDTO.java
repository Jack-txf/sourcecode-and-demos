package com.feng.nettysp.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Description: 添加好友的请求
 * @Author: txf
 * @Date: 2025/5/7
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddFriendDTO {
    private String uid;
    private String targetUid;
}
