Sentinel 的使用可以分为两个部分:

- 核心库（Java 客户端）：不依赖任何框架/库，能够运行于 Java 8 及以上的版本的运行时环境，同时对 Dubbo / Spring Cloud 等框架也有较好的支持（见 [主流框架适配](https://sentinelguard.io/zh-cn/docs/open-source-framework-integrations.html)）。
- 控制台（Dashboard）：Dashboard 主要负责管理推送规则、监控、管理机器信息等。

官方文档： https://sentinelguard.io/zh-cn/docs/quick-start.html

（1）服务雪崩
（2）服务降级
（3）服务熔断
（4）服务限流

# 1.simple-demo

**资源：**资源是 Sentinel 中的核心概念之一。最常用的资源是我们代码中的 Java 方法。 当然，您也可以更灵活的定义你的资源，例如，把需要控制流量的代码用 Sentinel API `SphU.entry("HelloWorld")` 和 `entry.exit()` 包围起来即可。在下面的例子中，我们将 `System.out.println("hello world");` 作为资源（被保护的逻辑），用 API 包装起来。参考代码如下:

```java
public static void main(String[] args) {
    // 配置规则.
    initFlowRules();

    while (true) {
        // 1.5.0 版本开始可以直接利用 try-with-resources 特性
        try (Entry entry = SphU.entry("HelloWorld")) {
            // 被保护的逻辑
            System.out.println("hello world");
	} catch (BlockException ex) {
            // 处理被流控的逻辑
	    System.out.println("blocked!");
	}
    }
}
```

**规则**: 流控规则来指定允许该资源通过的请求次数



# 2.springboot整合

**控制台：** Sentinel 开源控制台支持实时监控和规则管理。
本项目maven导入的sentinel版本是1.8.6，控制台版本一定要一致哦

[启动控制台]：(第一个是把自己也加入监控了)<br/>
java -Dserver.port=8888 -Dcsp.sentinel.dashboard.server=localhost:8888 -Dproject.name=sentinel-dashboard -jar sentinel-dashboard-1.8.6.jar  <br/>
java -Dserver.port=8888 -jar sentinel-dashboard-1.8.6.jar <br/>

boot应用的配置文件：

```yml
server:
  port: 9999
spring:
  application:
    name: application-1
  cloud:
    sentinel:
      transport:
        port: 8719
        dashboard: http://localhost:8888
```

