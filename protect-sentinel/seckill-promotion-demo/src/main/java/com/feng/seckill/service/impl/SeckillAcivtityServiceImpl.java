package com.feng.seckill.service.impl;

import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feng.seckill.constant.RedisKey;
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
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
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
    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public List<Goods> getActivityGoodsByActId(Integer activityId) {
        // 直接从缓存里面那数据
        /*
        TODO 需要改进：比如说判断活动是否结束，该活动id是否存在之类的等等
         这里为了简便这些校验没有做，感兴趣的话，读者可以自行加上
        */
        String key = RedisKey.SECKILL_ACTIVITY_GOODS_INFO + activityId;
        if ( redisTemplate.opsForHash().size(key) > 0 ) {
            // 找到这个活动的所有商品ID
            Map<Object, Object> entries = redisTemplate.opsForHash().entries(key);
            return entries.values().stream().map(entry -> JSON.parseObject(entry.toString(), Goods.class)).collect(Collectors.toList());
        }
        return Collections.emptyList();
    }

    /*
    * TODO 需要验证参数：比如说秒杀库存不能比原库存多，下单的时候要看限购数，时间合理性等等，
    *  这里为了简便这些校验没有做，感兴趣的话，读者可以自行加上 【管理员的】
    * */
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
            // 放入缓存
            saveToRedis(activityInfo, seckillActivity.getSeckillActivityId());
        }
        return true;
    }

    private void saveToRedis(ActivityInfo activityInfo, Integer activityId) {
        List<SeckillGood> goods = activityInfo.getSeckillGoods();
        Map<String, String> map = new HashMap<>();
        goods.forEach(good -> {
            map.put(good.getGoodsId().toString(), good.getSeckillStock().toString());
        });
        // 2.存入秒杀活动的商品信息 -- 先查数据库
        List<Goods> goods1 = goodsTabService.getBaseMapper().selectBatchIds(
                goods.stream().map(SeckillGood::getGoodsId).collect(Collectors.toList()));
        for (int i = 0; i < goods1.size(); i++) {
            Goods goods2 = goods1.get(i);
            goods2.setStock(Integer.valueOf(map.get(goods2.getGoodsId().toString())));
        }

        // 1.存入秒杀库存信息
        String key = RedisKey.SECKILL_ACTIVITY_STOCK + activityId.toString();
        redisTemplate.opsForHash().putAll(key, map); // 操作hash类型，记得配置类里面的序列化方式啊


        Map<String, String> goodsMap = goods1.stream()
                .collect(Collectors.toMap(
                        (g ) -> g.getGoodsId().toString(),
                        (JSON::toJSONString) // JSON.toJSONString
                ));

        String key2 = RedisKey.SECKILL_ACTIVITY_GOODS_INFO + activityId;
        redisTemplate.opsForHash().putAll(key2, goodsMap);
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

