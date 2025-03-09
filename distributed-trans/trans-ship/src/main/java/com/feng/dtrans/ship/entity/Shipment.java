package com.feng.dtrans.ship.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * (Shipment)实体类
 * @author makejava
 * @since 2025-03-09 16:50:31
 */
@TableName("shipment")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Shipment implements Serializable {
    private static final long serialVersionUID = -41529268694265502L;
    /**
     * 运单号
     */
    private String shipId;
    /**
     * 订单号
     */
    private String orderId;
    /**
     * 快递名称
     */
    private String shipmentName;
    /**
     * 运费
     */
    private Double shipCost;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date modifyTime;

}

