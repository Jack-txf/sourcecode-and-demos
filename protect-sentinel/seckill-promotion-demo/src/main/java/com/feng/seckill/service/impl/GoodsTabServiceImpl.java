package com.feng.seckill.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feng.seckill.mapper.GoodsTabDao;
import com.feng.seckill.pojo.Goods;
import com.feng.seckill.service.GoodsTabService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * (GoodsTab)表服务实现类
 *
 * @author makejava
 * @since 2025-07-08 10:14:20
 */
@Service("goodsTabService")
public class GoodsTabServiceImpl extends ServiceImpl<GoodsTabDao, Goods> implements GoodsTabService {
    @Resource
    private GoodsTabDao goodsTabDao;
    @Override
    public void updateStockBatch(List<Goods> goods) {
        goodsTabDao.updateStockBatch(goods);
    }
}

