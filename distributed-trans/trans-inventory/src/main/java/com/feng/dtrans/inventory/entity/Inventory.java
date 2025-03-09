package com.feng.dtrans.inventory.entity;


import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * (Inventory)表实体类
 *
 * @author makejava
 * @since 2025-03-09 17:04:59
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@TableName("inventory")
public class Inventory implements Serializable {
    private static final long serialVersionUID = 1L;
    //物品ID
    @TableId(type = IdType.ASSIGN_ID)
    private Integer goodsId;
    //物品名称
    private String goodsName;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date modifyTime;
    //剩余库存
    private Integer inventory;
}

