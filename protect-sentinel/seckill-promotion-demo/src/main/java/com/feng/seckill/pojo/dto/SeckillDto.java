package com.feng.seckill.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @version 1.0
 * @Author
 * @Date 2025/7/8 13:19
 * @注释
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SeckillDto {
    private String username;
    private String info;

    private Integer activityId; // 活动id
    private Integer goodsId; // 抢购的是哪个商品
    private Integer num; // 抢购的数量
}
