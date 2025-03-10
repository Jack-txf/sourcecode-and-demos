package com.feng.dtrans.inventory.controller;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.feng.dtrans.inventory.entity.Inventory;
import com.feng.dtrans.inventory.entity.R;
import com.feng.dtrans.inventory.service.InventoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;
import java.util.Random;

/**
 * @Description: 库存
 * @Author: txf
 * @Date: 2025/3/9
 */
@RestController
@RequestMapping("/inventory")
@Slf4j
public class InventoryController {
    @Resource
    private InventoryService inventoryService;

    @PostMapping("/subInventory")
    // @Transactional // 【************分布式事务-1】
    public R subInventory(@RequestParam Integer goodsId, @RequestParam Integer num){
        log.info("【扣减库存开始了】! {}, {}", goodsId, num);
        //减库存
        Inventory goodsInventory = inventoryService.getById(goodsId);

        // 按道理来说，能下到单的话，肯定是最开始就判断了库存的
        if (goodsInventory.getInventory() < num){
            return R.fail().setData("msg", goodsInventory.getGoodsName() + "库存不足！");
        }

        LambdaUpdateWrapper<Inventory> wrapper = new LambdaUpdateWrapper<>();
        wrapper.set(Inventory::getInventory, goodsInventory.getInventory() - num)
                .eq(Inventory::getGoodsId, goodsId);
        inventoryService.update(wrapper);

        // 【************分布式事务-1】
        // int tmp = 5 / 0;

        return R.success().setData("msg", goodsInventory.getGoodsName() + "减库存成功！");
    }
}
