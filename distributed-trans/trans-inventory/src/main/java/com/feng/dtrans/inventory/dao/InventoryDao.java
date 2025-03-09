package com.feng.dtrans.inventory.dao;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import com.feng.dtrans.inventory.entity.Inventory;

@Mapper
public interface InventoryDao extends BaseMapper<Inventory> {
}

