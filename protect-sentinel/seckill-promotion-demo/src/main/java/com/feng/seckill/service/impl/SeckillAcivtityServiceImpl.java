package com.feng.seckill.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feng.seckill.mapper.GoodsTabDao;
import com.feng.seckill.mapper.SeckillActivityDao;
import com.feng.seckill.pojo.ActGoods;
import com.feng.seckill.pojo.Goods;
import com.feng.seckill.pojo.SeckillActivity;
import com.feng.seckill.pojo.dto.ActivityInfo;
import com.feng.seckill.pojo.dto.SeckillGood;
import com.feng.seckill.service.ActGoodsService;
import com.feng.seckill.service.GoodsTabService;
import com.feng.seckill.service.SeckillActivityService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * (SeckillAcivity)表服务实现类
 *
 * @author makejava
 * @since 2025-07-08 10:14:20
 */
@Service("seckillActivityService")
public class SeckillAcivtityServiceImpl extends ServiceImpl<SeckillActivityDao, SeckillActivity> implements SeckillActivityService {
    @Resource
    private SeckillActivityDao seckillActivityDao;
    @Resource
    private ActGoodsService actGoodsService;
    @Resource
    private GoodsTabService goodsTabService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean createSeckill(ActivityInfo activityInfo) {
        // 1.先往秒杀活动表里面插入数据
        SeckillActivity seckillActivity = buildSeckillActivity(activityInfo);
        boolean result = seckillActivityDao.insert(seckillActivity) > 0;
        if ( !result ) { return false;}
        // 2.往秒杀商品表里面插入数据
        List<ActGoods> actGoods = buildActGoods(seckillActivity.getSeckillActivityId(), activityInfo);
        boolean saveBatch = actGoodsService.saveBatch(actGoods);
        // 3.将此秒杀放入缓存中
        if ( saveBatch ) {
            // 扣掉goods表中的库存
            goodsTabService.updateStockBatch(buildUpdateStock(activityInfo.getSeckillGoods()));


        }
        return true;
    }
    private List<Goods> buildUpdateStock(List<SeckillGood> gs) {
        return gs.stream().map(goods -> {
            Goods g = new Goods();
            g.setGoodsId(goods.getGoodsId());
            g.setStock(goods.getSeckillStock());
            return g;
        }).collect(Collectors.toList());
    }

    private SeckillActivity buildSeckillActivity(ActivityInfo activityInfo) {
        SeckillActivity seckillActivity = new SeckillActivity();
        seckillActivity.setActivityName(activityInfo.getActivityName());
        seckillActivity.setStartTime(activityInfo.getStartTime());
        seckillActivity.setEndTime(activityInfo.getEndTime());
        seckillActivity.setShowTime(activityInfo.getShowTime());
        return seckillActivity;
    }
    private List<ActGoods> buildActGoods( Integer seckillActivityId, ActivityInfo activityInfo) {
        return activityInfo.getSeckillGoods().stream().map(seckillGood -> {
            ActGoods actGoods = new ActGoods();
            actGoods.setActId(seckillActivityId);
            actGoods.setGoodsId(seckillGood.getGoodsId());
            actGoods.setSeckillStock(seckillGood.getSeckillStock());
            actGoods.setSeckillPrice(seckillGood.getSeckillPrice());
            actGoods.setLimited(seckillGood.getLimited());
            return actGoods;
        }).collect(Collectors.toList());
    }
}

