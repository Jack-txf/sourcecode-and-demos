package com.feng.seckill.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * @version 1.0
 * @Author
 * @Date 2025/7/8 10:33
 * @注释
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActivityInfo implements Serializable {
    private static final long serialVersionUID = 1L;

    //秒杀活动名称
    private String activityName;
    //活动开始时间
    private Date startTime;
    //活动结束时间
    private Date endTime;
    //活动最开始展示给用户的时间
    private Date showTime;

    private List<SeckillGood> seckillGoods;
}
