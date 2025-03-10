package com.feng.dtrans.ship.controller;

import com.feng.dtrans.ship.entity.R;
import com.feng.dtrans.ship.entity.Shipment;
import com.feng.dtrans.ship.service.ShipmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/9
 */
@RestController
@RequestMapping("/ship")
@Slf4j
public class ShipController {
    @Resource
    private ShipmentService shipmentService;

    @PostMapping("/createShip")
    public R createShip(@RequestParam String orderId){
        log.info("【创建快递记录开始了】! {}", orderId);
        String shipId = "JD" + System.currentTimeMillis();
        shipmentService.save(new Shipment(shipId, orderId, "shipmentName: 京东", 10.0, null, null));
        return R.success().setData("msg", "JD快递创建成功，等待发货:" + shipId).setData("shipId", shipId);
    }
}
