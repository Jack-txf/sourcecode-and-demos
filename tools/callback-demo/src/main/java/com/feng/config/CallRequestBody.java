package com.feng.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;
/**
 * @version 1.0
 * @Author txf
 * @Date 2025/3/28 10:43
 * @注释 回调请求体
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CallRequestBody implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 回调类型
     * sendGoods - 订单发货成功回调
     * auditService - 售后审核通过、或者拒绝回调
     * confirmReceive - 阅淘网手动确认收货回调
     * changeOrder -改单通知
     */
    private String msgType;

    private String orderMasterSn;

    /*
        {
            "shipmentSn": "xxxx",
            "shipmentName": "中通快递",
            "orderDetailIds":["xxx1", "xxx2"]
        }
     */
    private ShipmentData shipmentData;
    /*
    [
        {"serviceOrderDetailId": "xxx1", "result":0 或者 1},
        {"serviceOrderDetailId": "xxx1", "result":0 或者 1},
    ]
     */
    private List<ServiceData> serviceData;
}
