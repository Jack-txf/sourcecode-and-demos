package com.feng.map;

import com.feng.map.obj.Student;

import java.util.*;
import java.util.concurrent.ConcurrentSkipListMap;

/**
 * @version 1.0
 * @Author
 * @Date 2025/3/21 10:38
 * @注释
 */
public class MapBaseIntro {
    public static void main(String[] args) {
        // testHashMap();
        testTreeMap();
    }
    public static void testSkipListMap() {
        ConcurrentSkipListMap<String, String> skipListMap = new ConcurrentSkipListMap<>();
    }

    public static void testSyncMap() {
        // 创建一个普通 HashMap
        Map<String, Integer> map = new HashMap<>();
        // 包装为线程安全的 Map
        Map<String, Integer> syncMap = Collections.synchronizedMap(map);
        // 多线程操作
        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                syncMap.put(Thread.currentThread().getName() + i, i);
            }
        };
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Map size: " + syncMap.size()); // 输出: 2000
    }

    public static void testHashMap() {
        Map<String, String> m = new HashMap<>(10);
        m.put("a", "a");
        m.put(null, "b");
        m.put(null, "c");
        m.put("c", null);
        m.get("a");
        String s = m.get(null);
        System.out.println(s);

        System.out.println(m.size());
    }

    public static void testHashTable() {
        Map<String, String> m = new Hashtable<>(10);
        m.put(null, "a");
    }

    public static void testTreeMap() {
        Map<Student, String> m = new TreeMap<>((o1, o2) -> {
            if (o1.getAge() == o2.getAge()) return 0;
            return o1.getAge() > o2.getAge() ? -1 : 1; // 返回1,排后面儿去， -1排前面
        });
        m.put(new Student("a", 10), "a");
        m.put(new Student("b", 2), "b");
        m.put(new Student("c", 15), "c");
        System.out.println(m);

        // Map<Student, String> m = new TreeMap<>();
        // m.put(new Student("a", 10), "a");
        // m.put(new Student("b", 2), "b");
        // m.put(new Student("c", 15), "c");
        // System.out.println(m);
    }
}
