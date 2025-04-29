package com.feng.tnacos.util;

import com.alibaba.nacos.api.NacosFactory;
import com.alibaba.nacos.api.PropertyKeyConst;
import com.alibaba.nacos.api.config.ConfigService;
import com.alibaba.nacos.api.exception.NacosException;
import com.alibaba.nacos.api.naming.NamingService;

import java.util.Properties;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/4/29 16:29
 * @注释 初始化Nacos
 */
public class NacosInstance {
    private static final String NACOS_ADDR = "127.0.0.1:8848"; // Nacos地址
    private static final String NAMESPACE = "3e8237cf-99d5-4c3f-9625-dfdb8f9a1698"; // 命名空间ID

    private static ConfigService configService = null;
    private static NamingService namingService = null;

    /*
    * 一个Nacos Java SDK实例只能用于获取同一个命名空间下的配置和服务，
    * 如果要获取不同的命名空间下的配置或服务，需要创建不同的Nacos Java SDK实例。
    * */
    public static ConfigService getNacosConfigService() throws NacosException {
        if (configService != null) {
            return configService;
        }
        Properties properties = new Properties();
        //# 指定Nacos-Server的地址
        properties.setProperty(PropertyKeyConst.SERVER_ADDR, NACOS_ADDR);
        //# 指定Nacos-SDK的命名空间
        properties.setProperty(PropertyKeyConst.NAMESPACE, NAMESPACE);
        configService = NacosFactory.createConfigService(properties);
        return configService;
    }

    public static NamingService getNacosNamingService() throws NacosException {
        if (namingService != null) {
            return namingService;
        }
        Properties properties = new Properties();
        properties.setProperty(PropertyKeyConst.SERVER_ADDR, NACOS_ADDR);
        properties.setProperty(PropertyKeyConst.NAMESPACE, NAMESPACE);
        namingService = NacosFactory.createNamingService(properties);
        return namingService;
    }
}
