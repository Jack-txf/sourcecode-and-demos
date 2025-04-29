package com.feng.tnacos.util;

import com.alibaba.nacos.api.config.ConfigService;
import com.alibaba.nacos.api.naming.NamingService;
import com.alibaba.nacos.api.naming.pojo.Instance;

import java.util.List;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/4/29 16:41
 * @注释 Nacos的操作类
 */
public class NacosOption {
    //=============配置中心部分
    // 1.获取配置
    public static String getConfig(ConfigService config, String dataId, String group) throws Exception {
        return config.getConfig(dataId, group, 5000);
    }
    //==============服务注册与发现部分
    // 1.注册实例 -- 单个注册
    public static void registerInstance( NamingService service, String serviceName, String ip, int port ) throws Exception {
        Instance instance = new Instance();
        instance.setIp(ip);
        instance.setPort(port);
        service.registerInstance(serviceName, "DEFAULT_GROUP", instance);
    }
    // 2.注销实例
    public static void deregisterInstance( NamingService service, String serviceName, String ip, int port ) throws Exception {
        Instance instance = new Instance();
        instance.setIp(ip);
        instance.setPort(port);
        service.deregisterInstance(serviceName, "DEFAULT_GROUP", instance);
    }
    // 3.获取指定服务名健康实例列表
    public static List<Instance> getHealthyInstances(NamingService service, String serviceName ) throws Exception {
        return service.selectInstances(serviceName, "DEFAULT_GROUP", true);
    }
}
