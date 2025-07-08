package com.feng.seckill.pojo;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * (GoodsTab)表实体类
 *
 * @author makejava
 * @since 2025-07-08 10:14:20
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("act_goods")
public class Goods implements Serializable {
    private static final long serialVersionUID = 1L;
//商品ID
    @TableId(type = IdType.AUTO)
    private Integer goodsId;

    private String goodsName;

    private Double sellPrice;
//库存数量
    private Integer stock;

    private Date createTime;

    private Date modifyTime;
}

