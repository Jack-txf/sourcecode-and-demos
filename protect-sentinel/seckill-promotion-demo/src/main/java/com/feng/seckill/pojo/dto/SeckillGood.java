package com.feng.seckill.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @version 1.0
 * @Author
 * @Date 2025/7/8 10:36
 * @注释
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SeckillGood implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer goodsId;
    private Integer seckillStock;
    private BigDecimal seckillPrice;
    private Integer limited;
}
