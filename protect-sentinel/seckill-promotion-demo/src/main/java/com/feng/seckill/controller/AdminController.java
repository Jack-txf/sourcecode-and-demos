package com.feng.seckill.controller;

import com.feng.seckill.common.R;
import com.feng.seckill.pojo.dto.ActivityInfo;
import com.feng.seckill.service.SeckillActivityService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @version 1.0
 * @Author
 * @Date 2025/7/8 10:30
 * @注释
 */
@RestController
@RequestMapping("/admin")
@Slf4j
public class AdminController {
    @Resource
    private SeckillActivityService seckillActivityService;

    // 1.创建秒杀活动
    @PostMapping("/createSeckill")
    public R createSeckill(@RequestBody ActivityInfo activityInfo) {
        log.info("创建秒杀活动：{}", activityInfo);
        boolean result = seckillActivityService.createSeckill(activityInfo);
        return R.success().setData("msg", "创建成功");
    }
}
