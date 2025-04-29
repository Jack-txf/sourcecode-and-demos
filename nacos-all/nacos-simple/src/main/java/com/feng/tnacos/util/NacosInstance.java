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
    // private static final String NAMESPACE = "3e8237cf-99d5-4c3f-9625-dfdb8f9a1698"; // 命名空间ID --- 公司电脑上面的
    private static final String NAMESPACE = "a5fd8c06-581c-475f-a202-d30431dc638a";  // 命名空间ID --- 自己电脑上面的

    private static ConfigService configService = null;
    private static NamingService namingService = null;

    /*
    * 一个Nacos Java SDK实例只能用于获取同一个命名空间下的配置和服务，
    * 如果要获取不同的命名空间下的配置或服务，需要创建不同的Nacos Java SDK实例。
    * */
    public static ConfigService getNacosConfigService( boolean single ) throws NacosException {
        if ( single ) { // 单例
            if (configService != null) {
                return configService;
            }
            configService = NacosFactory.createConfigService(genProperties());
            return configService;
        } else { // 多例
            return NacosFactory.createConfigService(genProperties());
        }

    }

    // 注册中心--------------
    public static NamingService getNacosNamingService( boolean single ) throws NacosException {
        if (single) { // 单例
            if (namingService != null) {
                return namingService;
            }
            namingService = NacosFactory.createNamingService(genProperties());
            return namingService;
        } else // 多例
            return NacosFactory.createNamingService(genProperties());
    }

    // 生成默认配置
    private static Properties genProperties() {
        Properties properties = new Properties();
        properties.setProperty(PropertyKeyConst.SERVER_ADDR, NACOS_ADDR);
        properties.setProperty(PropertyKeyConst.NAMESPACE, NAMESPACE);
        return properties;
    }
}
