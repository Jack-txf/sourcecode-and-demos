package com.feng.controller;

import com.feng.config.CallRequestBody;
import org.springframework.web.bind.annotation.*;

/**
 * @version 1.0
 * @Author
 * @Date 2025/3/31 12:30
 * @注释
 */
@RestController
@RequestMapping("/outshop/call")
public class CallController {
    @GetMapping("/callBack")
    public String callBack(){
        return "success";
    }

    @PostMapping("/callBack")
    public String callBackPost(@RequestBody CallRequestBody callRequestBody){
        System.out.println("【ytw的回调来了】");
        System.out.println("类型：" + callRequestBody.getMsgType());
        System.out.println("======================================");
        System.out.println("订单号：" + callRequestBody.getOrderMasterSn());
        System.out.println("======================================");
        System.out.println("售后通知：" + callRequestBody.getServiceData());
        System.out.println("======================================");
        System.out.println("物流通知：" + callRequestBody.getShipmentData());
        return "success";
    }
}
