package com.feng.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/3/3 15:34
 * @注释 测试对象
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Datasource {
    private String name;
    private Class<?> driverClassName;
    private String url;
    private String username;
    private String password;
}
