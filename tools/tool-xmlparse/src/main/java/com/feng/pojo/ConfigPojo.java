package com.feng.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/3/3 15:32
 * @注释 xml配置类对象
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConfigPojo {
    private int port;
    private String appName;
    private String registry;
    private String compressor;

    private List<String> services;
    private List<Datasource> dataSources;

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("ConfigPojo【 \n");
        sb.append("端口：").append(port).append("\n");
        sb.append("应用名称：").append(appName).append("\n");
        sb.append("注册中心：").append(registry).append("\n");
        sb.append("压缩方式：").append(compressor).append("\n");
        sb.append("服务列表：").append(services).append("\n");
        sb.append("数据源列表：\n");
        for (Datasource dataSource : dataSources) {
            sb.append(" \t数据源：").append(dataSource).append("\n");
        }
        sb.append("】\n");
        return sb.toString();
    }
}
