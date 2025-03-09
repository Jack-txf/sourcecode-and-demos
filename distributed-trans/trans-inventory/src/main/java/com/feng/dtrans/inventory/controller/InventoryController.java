package com.feng.dtrans.inventory.controller;

import com.feng.dtrans.inventory.service.InventoryService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Description: 库存
 * @Author: txf
 * @Date: 2025/3/9
 */
@RestController
@RequestMapping("/inventory")
public class InventoryController {
    @Resource
    private InventoryService inventoryService;

    @PostMapping("/subInventory")
    public void subInventory(Integer goodsId, Integer num){
        //减库存
    }
}
