package com.feng.protect.boot1.service;

import com.feng.protect.boot1.config.LimitConfig;
import com.feng.protect.boot1.pojo.Goods;
import org.springframework.stereotype.Service;
import java.util.UUID;

/**
 * @Description: 秒杀服务
 * @Author: txf
 * @Date: 2025/3/12
 */
@Service("seckillService")
public class SeckillService {


    public String seckill(String userId, String goodsId, Integer num) {
        Goods goods = LimitConfig.getGoods(goodsId);
        if (goods.getInventory().get() >= num) {
            goods.getInventory().addAndGet(-num);
            System.out.println("用户" + userId + "秒杀" + goods.getGoodsName() + "成功");
            System.out.println(goods);
        } else {
            return "库存不足";
        }
        return "秒杀成功, 订单号:" + UUID.randomUUID();
    }
}
