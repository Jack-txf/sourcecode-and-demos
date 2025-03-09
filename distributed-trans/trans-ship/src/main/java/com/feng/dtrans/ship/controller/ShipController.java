package com.feng.dtrans.ship.controller;

import com.feng.dtrans.ship.entity.Shipment;
import com.feng.dtrans.ship.service.ShipmentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/9
 */
@RestController
@RequestMapping("/ship")
public class ShipController {
    @Resource
    private ShipmentService shipmentService;

    @PostMapping("/send")
    public String send(@RequestBody Shipment shipment ){
        shipmentService.save(shipment);
        return "success";
    }
}
