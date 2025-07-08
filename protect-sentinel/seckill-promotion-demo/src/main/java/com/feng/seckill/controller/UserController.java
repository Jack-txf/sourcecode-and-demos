package com.feng.seckill.controller;

import com.feng.seckill.common.R;
import com.feng.seckill.pojo.Goods;
import com.feng.seckill.service.SeckillActivityService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
public class UserController {
    @Resource
    private SeckillActivityService seckillActivityService;

    // 1.获取制定秒杀活动的商品信息
    @GetMapping("/getActivityGoods")
    public R getActivityGoods(@RequestParam("actId") Integer activityId ) {
        List<Goods> goods = seckillActivityService.getActivityGoodsByActId(activityId);
        return R.success().setData("goods", goods);
    }
}
