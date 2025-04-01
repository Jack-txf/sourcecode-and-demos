package com.feng.mapper;

import com.feng.entity.Inventory;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/30
 */
public interface InventoryMapper {
    List<Inventory> getAllInventory();
    Inventory getInventoryById(@Param("id") Integer id);
}
