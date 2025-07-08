package com.feng.seckill.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feng.seckill.pojo.Goods;
import com.feng.seckill.pojo.SeckillActivity;
import com.feng.seckill.pojo.dto.ActivityInfo;

import java.util.List;

/**
 * (SeckillAcivity)表服务接口
 *
 * @author makejava
 * @since 2025-07-08 10:14:20
 */
public interface SeckillActivityService extends IService<SeckillActivity> {

    boolean createSeckill(ActivityInfo activityInfo);

    List<Goods> getActivityGoodsByActId(Integer activityId);
}

