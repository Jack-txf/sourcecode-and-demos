package com.feng.seckill.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feng.seckill.pojo.Goods;

import java.util.List;


/**
 * (GoodsTab)表服务接口
 *
 * @author makejava
 * @since 2025-07-08 10:14:20
 */
public interface GoodsTabService extends IService<Goods> {

    void updateStockBatch(List<Goods> goods);
}

