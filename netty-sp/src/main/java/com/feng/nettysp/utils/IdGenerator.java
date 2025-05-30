package com.feng.nettysp.utils;

import cn.hutool.core.lang.Snowflake;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/5/30 10:21
 * @注释 ID生成器
 */
public class IdGenerator {
    private static final Snowflake SNOWFLAKE = new Snowflake(1, 1);
    public static long nextId() {
        return SNOWFLAKE.nextId(); // 64位ID (时间戳+机器ID+序列号)
    }
}
