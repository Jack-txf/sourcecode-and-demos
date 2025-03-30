package com.feng.entity;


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
public class Inventory implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer goodsId;
    //物品名称
    private String goodsName;

    private Date createTime;

    private Date modifyTime;
    //剩余库存
    private Integer inventory;
}

