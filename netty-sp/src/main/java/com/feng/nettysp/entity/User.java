package com.feng.nettysp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/5/4
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private String uid;
    private String name;
    private String username;
    private String password;
    private String email;
    private String token;
}
