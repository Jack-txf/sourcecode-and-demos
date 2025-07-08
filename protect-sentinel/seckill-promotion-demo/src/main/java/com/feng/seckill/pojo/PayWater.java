package com.feng.seckill.pojo;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * (PayWater)表实体类
 *
 * @author makejava
 * @since 2025-07-08 10:14:20
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("pay_water")
public class PayWater implements Serializable {
    private static final long serialVersionUID = 1L;
//流水ID
    private String waterId;
//订单ID
    private String orderId;
//支付方式
    private Integer payType;
//该流水是否支付 0-否 1-是
    private Integer payStatus;
//支付金额，单位是元
    private Double payMoney;

    private Date createTime;

    private Date modifyTime;
}

