package com.feng.dtrans.order.controller;

import com.feng.dtrans.order.entity.Order;
import com.feng.dtrans.order.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Description: 订单
 * @Author: txf
 * @Date: 2025/3/9
 */
@RestController
@RequestMapping("/order")
public class OrderController {
    @Resource
    private OrderService orderService;

    /**
     * 入口：(分布式事务)
     * 1.下订单【生成订单数据插入order表】
     * 2.扣减库存【调用库存服务，扣减库存】
     * 3.生成快递记录【待发货状态】
     */
    @PostMapping("/submit")
    public void add(@RequestBody Order order){
        /*
        {
            "user": "txf",
            "goodsId": 1,
            "goodsName": "华为手机",
            "goodsNum": 1,
            "payAmount": 1999.99
        }
         */
        // 1. 模拟生成订单号
        String orderId = String.valueOf(System.currentTimeMillis());
        order.setOrderId(orderId);
        orderService.save(order);
        // 2.扣减库存

        // 3.生成快递记录

    }
}
