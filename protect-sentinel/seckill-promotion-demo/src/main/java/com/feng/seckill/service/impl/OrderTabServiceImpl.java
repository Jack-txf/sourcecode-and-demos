package com.feng.seckill.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feng.seckill.constant.RedisKey;
import com.feng.seckill.mapper.OrderTabDao;
import com.feng.seckill.pojo.OrderTab;
import com.feng.seckill.pojo.dto.SeckillDto;
import com.feng.seckill.service.OrderTabService;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.data.redis.core.script.RedisScript;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

/**
 * (OrderTab)表服务实现类
 *
 * @author makejava
 * @since 2025-07-08 10:14:20
 */
@Service("orderTabService")
@Slf4j
public class OrderTabServiceImpl extends ServiceImpl<OrderTabDao, OrderTab> implements OrderTabService {
    @Resource
    private RedissonClient redissonClient;
    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public String seckillOrder(SeckillDto seckillDto) {
        // TODO 校验参数 比如说时间范围啊等等基本参数 有无该活动、或者该商品是否在该活动里面[ 这些细节就交由读者自行实现了]
        Integer activityId = seckillDto.getActivityId();
        Integer goodsId = seckillDto.getGoodsId();
        // 尝试锁库存 -- 可以用分布式锁redisson
        String lockKey = buildDistributedLockKey(activityId, goodsId);
        RLock lock = redissonClient.getLock(lockKey);
        try {
            boolean tryLock = lock.tryLock(3, -1, TimeUnit.SECONDS); // leaseTime指定为-1，启动默认的看门狗
            if (!tryLock) {
                log.info("获取锁失败");
                return "当前活动人数较多，请重试！";
            }
            // 获取锁成功 判断并扣减库存
            String res = judgeStocksAndDec(activityId, goodsId, seckillDto.getNum());
            if ( !"ok".equals(res) ) return res; // 扣减库存失败-库存不足了
            // TODO 创建订单
            // 方式一：直接创建订单
            // 方式二：发送消息到消息队列-创建订单

        } catch (InterruptedException e) {
            log.info("获取锁出现异常");
        } finally {
            if ( lock != null && lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
        return "恭喜您抢到了！";
    }

    private String judgeStocksAndDec(Integer activityId, Integer goodsId, Integer goodsNum ) {
        // 2.lua脚本原子叛断库存，并扣减库存
        RedisScript<Long> redisScript = getScript(); // 定义Lua脚本
        String key = RedisKey.SECKILL_ACTIVITY_STOCK + activityId;
        Long result = redisTemplate.execute(
                redisScript, // 脚本
                Arrays.asList(key, String.valueOf(goodsId)), // keys
                goodsNum // 参数
        );
        if ( result == 0 ) return "库存不足!";
        return "ok";
        // 1.普通方法
        //Integer goodsStock = (Integer) redisTemplate.opsForHash().get("seckillAct" + seckillId, String.valueOf(goodsId));
        //log.info("redis {}",goodsStock);
        //if ( goodsStock == null || goodsStock < goodsNum) return "库存不足!";
        //redisTemplate.opsForHash().increment("seckillAct" + seckillId, String.valueOf(goodsId), -goodsNum);
        //return "ok";
    }

    private static RedisScript<Long> getScript() {
        String script =
                "local current = redis.call('HGET', KEYS[1], KEYS[2])\n" +
                "if not current or tonumber(current) < tonumber(ARGV[1]) then\n" +
                "    return 0\n" +
                "else\n" +
                "    redis.call('HINCRBY', KEYS[1], KEYS[2], -tonumber(ARGV[1]))\n" +
                "    return 1\n" +
                "end";
        return new DefaultRedisScript<>(script, Long.class);
    }

    private String buildDistributedLockKey(Integer activityId, Integer goodsId) {
        // 同一个活动中的同一个商品只允许一个线程来扣库存
        return "seckill:activity:" + activityId + ":goods:" + goodsId;
    }
}

