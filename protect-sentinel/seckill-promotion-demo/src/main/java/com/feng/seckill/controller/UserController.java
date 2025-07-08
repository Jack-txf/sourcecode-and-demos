package com.feng.seckill.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.feng.seckill.common.R;
import com.feng.seckill.pojo.Goods;
import com.feng.seckill.pojo.dto.SeckillDto;
import com.feng.seckill.service.OrderTabService;
import com.feng.seckill.service.SeckillActivityService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @version 1.0
 * @Author
 * @Date 2025/7/8 13:04
 * @注释
 */
@RestController
@RequestMapping("/user")
@Slf4j
public class UserController {
    @Resource
    private SeckillActivityService seckillActivityService;
    @Resource
    private OrderTabService orderTabService;

    // 1.获取制定秒杀活动的商品信息
    @GetMapping("/getActivityGoods")
    public R getActivityGoods(@RequestParam("actId") Integer activityId ) {
        List<Goods> goods = seckillActivityService.getActivityGoodsByActId(activityId);
        return R.success().setData("goods", goods);
    }

    // 2.抢购活动中的某个商品
    /*
    TODO
    * */
    @PostMapping("/seckillGood")
    @SentinelResource(value = "seckillGood", fallback = "seckillGoodFallback") // 添加sentinel限流
    public R seckillGood(@RequestBody SeckillDto seckillDto) {
        //log.info("【秒杀开始】-- {}", seckillDto);
        String msg = orderTabService.seckillOrder(seckillDto);
        if ( "恭喜您抢到了！".equals( msg) ) {
            log.info("【秒杀成功】-- {}", seckillDto);
        }
        return R.success().setData("msg", msg);
    }

    public R seckillGoodFallback(SeckillDto seckillDto, Throwable e) {
        log.error("【秒杀失败】-- 超出系统阈值了, {}", seckillDto);
        return R.fail(500).setData("msg", "当前抢购人数太多了~~~");
    }
}
