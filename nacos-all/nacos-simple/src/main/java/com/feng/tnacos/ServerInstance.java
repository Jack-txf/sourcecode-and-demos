package com.feng.tnacos;

import com.alibaba.nacos.api.naming.NamingService;
import com.feng.tnacos.util.NacosInstance;
import com.feng.tnacos.util.NacosOption;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/4/29 16:57
 * @注释 服务实例-样例
 */
public class ServerInstance {
    public static void main(String[] args) throws Exception {
        NamingService service = NacosInstance.getNacosNamingService();
        // 注册一个实例
        NacosOption.registerInstance(service, "test-service", "127.0.0.1", 8080);
        Thread.sleep(60000); // 睡60秒
        // 注销实例
        NacosOption.deregisterInstance(service, "test-service", "127.0.0.1", 8080);
    }
}
