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
// 模拟服务提供者--------------
public class ServerRegister {
    // 模拟注册两个服务
    public static void main(String[] args) throws Exception {
        // 注册两个相同的服务【服务名称一样】
        Thread thread = new Thread(() -> registerInstance(888, 8080));
        Thread thread2 = new Thread(() -> registerInstance(888, 8081));
        // 注册两个不同的服务【服务名称不一样】
        // Thread thread = new Thread(() -> registerInstance(888, 8080));
        // Thread thread2 = new Thread(() -> registerInstance(889, 8081));
        thread.start();
        thread2.start();
        thread.join();
        thread2.join();
    }

    public static void registerInstance( int index, int port ) {
        try {
            NamingService service = NacosInstance.getNacosNamingService(false);
            // 注册一个实例
            NacosOption.registerInstance(service, "test-service-" + index, "127.0.0.1", port);
            System.out.println("注册成功: test-service-" + index + ":" + port);
            Thread.sleep(60000); // 睡60秒
            // 注销实例
            NacosOption.deregisterInstance(service, "test-service-" + index, "127.0.0.1", 8080);
            service.shutDown(); // 关闭
        } catch ( Exception e ) {
            e.printStackTrace();
        }
    }
}
