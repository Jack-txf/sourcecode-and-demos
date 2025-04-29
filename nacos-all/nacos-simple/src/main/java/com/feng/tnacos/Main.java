package com.feng.tnacos;

import com.alibaba.nacos.api.config.ConfigService;
import com.feng.tnacos.util.NacosInstance;
import com.feng.tnacos.util.NacosOption;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/4/29 16:51
 * @注释 测试类
 */
public class Main {
    public static void main(String[] args) throws Exception {
        ConfigService configService = NacosInstance.getNacosConfigService();
        String properties = NacosOption.getConfig(configService, "test.properties", "DEFAULT_GROUP");
        System.out.println(properties);
    }
}
