package com.feng;

import com.feng.entity.Inventory;
import com.feng.mapper.InventoryMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/30
 */
public class Test01 {
    public static void main(String[] args) {
        String configFile = "mybatis-config.xml";
        try (
                // 1. 加载配置文件
                InputStream inputStream = Resources.getResourceAsStream(configFile)) {
            // 2. 创建 SqlSessionFactory 对象
            SqlSessionFactory sessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
            // 3. 获取 SqlSession 对象
            SqlSession sqlSession = sessionFactory.openSession();
            InventoryMapper inventoryMapper = sqlSession.getMapper(InventoryMapper.class);
            // 调用mapper的方法
            List<Inventory> allInventory = inventoryMapper.getAllInventory();
            for (Inventory inventory : allInventory) {
                System.out.println(inventory);
            }

            // System.out.println(inventoryMapper.getInventoryById(1));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
