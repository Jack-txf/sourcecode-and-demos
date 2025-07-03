package com.feng.protect.boot1.blockhandler;

import com.alibaba.csp.sentinel.slots.block.BlockException;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/3/12 15:49
 * @注释 hello请求的限流处理
 */

// 对应处理 BlockException 的函数名称，可选项。blockHandler 函数访问范围需要是 public，返回类型需要与原方法相匹配，
// 参数类型需要和原方法相匹配并且最后加一个额外的参数，类型为 BlockException
// 可以指定 blockHandlerClass 为对应的类的 Class 对象，注意对应的函数必需为 static 函数，否则无法解析。
public class HelloBlockHandler {
    public static String helloBlockHandler(String name, BlockException ex) {
        System.out.println("当前访问人数过多！" +  name);
        return "限流了.....当前访问人数过多";
    }
}
