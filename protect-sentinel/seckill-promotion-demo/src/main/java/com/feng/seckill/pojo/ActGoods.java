package com.feng.seckill.pojo;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * (ActGoods)表实体类
 *
 * @author makejava
 * @since 2025-07-08 10:14:13
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("act_goods")
public class ActGoods implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Integer relatedId;
//活动ID
    private Integer actId;
//商品ID
    private Integer goodsId;
//秒杀数量
    private Integer seckillStock;
//每人限购几个
    private Integer limited;
//秒杀价格
    private BigDecimal seckillPrice;

}

