package com.feng.nettysp.common;

import java.util.HashMap;
import java.util.Map;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/5/4
 */
public class R {
    private final Integer code;
    private final Map<String, Object> data;

    public Map<String, Object> getData() {
        return data;
    }

    public Integer getCode() {
        return code;
    }

    private R(Integer code ) {
        this.code = code;
        this.data = new HashMap<>();
    }

    public static R success(String msg) {
        R r = new R(200);
        r.data.put("msg", msg);
        return r;
    }
    public static R success() {
        R r = new R(200);
        r.data.put("msg", "响应成功！");
        return r;
    }

    public static R fail(String msg) {
        R r = new R(500);
        r.data.put("msg", msg);
        return r;
    }

    public static R fail() {
        R r = new R(500);
        r.data.put("msg", "响应失败！");
        return r;
    }

    public R put(String key, Object value) {
        this.data.put(key, value);
        return this;
    }
}
