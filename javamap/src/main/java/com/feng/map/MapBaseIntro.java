package com.feng.map;

import java.util.HashMap;
import java.util.Map;

/**
 * @version 1.0
 * @Author
 * @Date 2025/3/21 10:38
 * @注释
 */
public class MapBaseIntro {
    public static void main(String[] args) {
        testHashMap();
    }

    public static void testHashMap() {
        Map<String, String> m = new HashMap<>();
        m.put("a", "a");
    }
}
