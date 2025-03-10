package com.feng.dtrans.order.entity;


import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * (Order)表实体类
 *
 * @author makejava
 * @since 2025-03-09 16:59:25
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@TableName("order_tab")
public class Order implements Serializable {
    private static final long serialVersionUID = 1L;
    //订单号
    @TableId(type = IdType.ASSIGN_ID)
    private String orderId;
    //支付用户
    private String user; // ============ 必传
    //支付金额
    private Double payAmount; // ============ 必传
    //物品ID
    private Integer goodsId; // ============ 必传
    //购买的物品名称
    private String goodsName; // ============ 必传
    // 数量
    private Integer goodsNum; // ============ 必传

    private Integer isValid;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date modifyTime;
}

