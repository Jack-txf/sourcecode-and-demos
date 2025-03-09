package com.feng.dtrans.inventory.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feng.dtrans.inventory.dao.InventoryDao;
import com.feng.dtrans.inventory.entity.Inventory;
import com.feng.dtrans.inventory.service.InventoryService;
import org.springframework.stereotype.Service;

/**
 * (Inventory)表服务实现类
 *
 * @author makejava
 * @since 2025-03-09 17:04:59
 */
@Service("inventoryService")
public class InventoryServiceImpl extends ServiceImpl<InventoryDao, Inventory> implements InventoryService {

}

