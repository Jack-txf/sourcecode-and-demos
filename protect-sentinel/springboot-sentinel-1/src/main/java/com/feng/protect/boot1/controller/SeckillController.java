package com.feng.protect.boot1.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.feng.protect.boot1.service.SeckillService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Description: 模拟高并发秒杀场景
 * @Author: txf
 * @Date: 2025/3/12
 */
@RestController
@RequestMapping("/seckill")
@Slf4j
public class SeckillController {
    @Resource
    private SeckillService seckillService;

    @GetMapping("/buy/{userId}/{goodsId}/{num}")
    @SentinelResource(
            value = "seckill",
            blockHandler = "seckillBlockHandler",   // 限流/熔断时的处理
            fallback = "seckillFallback"            // 业务异常时的降级
    )
    public String buy(@PathVariable("userId") String userId,
                      @PathVariable("goodsId") String goodsId,
                      @PathVariable("num") Integer num) {
        return seckillService.seckill(userId, goodsId, num);
    }

    // 限流或熔断时的处理逻辑
    public String seckillBlockHandler(String userId, String goodsId, Integer num, BlockException ex) {
        getError(userId, goodsId, num, ex);
        return "秒杀太火爆了，请稍后再试！";  // 统一返回友好提示
    }

    // 业务异常降级处理（如库存不足）
    public String seckillFallback(String userId, String goodsId, Integer num, Throwable t) {
        getError(userId, goodsId, num, t);
        return "秒杀活动已结束，敬请期待下一场！";
    }

    private static void getError(String userId, String goodsId, Integer num, Throwable t) {
        log.error("{} 秒杀 {}: {}个,失败，{}", userId, goodsId, num, t.getMessage());
    }
}
