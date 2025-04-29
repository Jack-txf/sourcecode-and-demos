package com.feng.tnacos;

import com.alibaba.nacos.api.config.ConfigService;
import com.alibaba.nacos.api.exception.NacosException;
import com.alibaba.nacos.api.naming.NamingService;
import com.alibaba.nacos.api.naming.listener.NamingEvent;
import com.alibaba.nacos.api.naming.pojo.Instance;
import com.feng.tnacos.util.NacosInstance;
import com.feng.tnacos.util.NacosOption;

import java.util.List;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/4/29 16:51
 * @注释 测试类
 */
public class ServerInstanceGet {
    public static void main(String[] args) throws Exception {
        // testServerList();
        testServerListChange();
    }
    // 3.监听指定服务名称下面的变化
    public static void testServerListChange() throws NacosException {
        NamingService namingService = NacosInstance.getNacosNamingService(false);
        namingService.subscribe("test-service-888", event -> {
            if (event instanceof NamingEvent) {
                System.out.println("服务列表发生变化，重新获取该服务名下的健康实例");
                try {
                    List<Instance> allInstances = namingService.selectInstances(((NamingEvent) event).getServiceName(), true);
                    allInstances.forEach(System.out::println);
                } catch (NacosException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        try {
            Thread.sleep(61000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        namingService.shutDown(); // 关闭
    }


    // 2.测试拉取服务列表
    public static void testServerList() throws NacosException {
        NamingService namingService = NacosInstance.getNacosNamingService(false);
        // List<Instance> allInstances = namingService.getAllInstances("test-service"); // 获取所有实例
        List<Instance> allInstances = namingService.selectInstances("test-service-888", true); // 获取所有健康实例
        for (Instance instance : allInstances) {
            System.out.println(instance.getIp() + ":" + instance.getPort());
        }
        namingService.shutDown(); // 关闭
    }

    // 1.测试简单的获取配置文件
    public static void testConfig() throws Exception {
        ConfigService configService = NacosInstance.getNacosConfigService(true);
        String properties = NacosOption.getConfig(configService, "test.properties", "DEFAULT_GROUP");
        System.out.println(properties);

        configService.shutDown(); // 关闭
    }
}
