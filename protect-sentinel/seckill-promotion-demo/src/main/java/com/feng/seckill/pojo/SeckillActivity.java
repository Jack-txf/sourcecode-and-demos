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
 * (SeckillAcivity)表实体类
 *
 * @author makejava
 * @since 2025-07-08 10:14:20
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("seckill_activity")
public class SeckillActivity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Integer seckillActivityId;
    //秒杀活动名称
    private String activityName;
    //活动开始时间
    private Date startTime;
    //活动结束时间
    private Date endTime;
    //活动最开始展示给用户的时间
    private Date showTime;

    private Date createTime;

    private Date modifyTime;
}

