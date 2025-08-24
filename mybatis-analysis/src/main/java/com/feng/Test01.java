package com.feng;

import com.feng.entity.Inventory;
import com.feng.entity.Test;
import com.feng.mapper.InventoryMapper;
import com.feng.mapper.TestMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/30
 */
public class Test01 {
    public static void main(String[] args) {
        // String configFile = "mybatis-config.xml";
        // try (
        //         // 1. 加载配置文件
        //         InputStream inputStream = Resources.getResourceAsStream(configFile)) {
        //     // 2. 创建 SqlSessionFactory 对象
        //     SqlSessionFactory sessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        //     // 3. 获取 SqlSession 对象
        //     SqlSession sqlSession = sessionFactory.openSession();
        //     InventoryMapper inventoryMapper = sqlSession.getMapper(InventoryMapper.class);
        //     // 调用mapper的方法
        //     List<Inventory> allInventory = inventoryMapper.getAllInventory();
        //     for (Inventory inventory : allInventory) {
        //         System.out.println(inventory);
        //     }
        //
        //     // System.out.println(inventoryMapper.getInventoryById(1));
        // } catch (IOException e) {
        //     throw new RuntimeException(e);
        // }

        try {
            test1();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void test1() throws IOException {
        String configFile = "mybatis-config.xml";
        try (
                // 1. 加载配置文件
                InputStream inputStream = Resources.getResourceAsStream(configFile)) {
            // 2. 创建 SqlSessionFactory 对象
            SqlSessionFactory sessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
            // 3. 获取 SqlSession 对象
            SqlSession sqlSession = sessionFactory.openSession();
            TestMapper testMapper = sqlSession.getMapper(TestMapper.class);
            // 2.批量插入
            List<Test> tests = new ArrayList<>();
            Random random = new Random();
            for (int i = 0; i < 1000; i++) {
                tests.add(new Test(null, random.nextInt(1000),random.nextInt(1000),random.nextInt(1000),
                        random.nextInt(1000),random.nextInt(1000),random.nextInt(1000), "title" + random.nextInt(1000)));
            }
            testMapper.insertBatch(tests);
            // 1. 调用mapper的方法: 查询
            List<Test> tests1 = testMapper.getAllTests();
            for (Test t : tests1) {
                System.out.println(t);
            }

            sqlSession.commit();
            // System.out.println(inventoryMapper.getInventoryById(1));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
