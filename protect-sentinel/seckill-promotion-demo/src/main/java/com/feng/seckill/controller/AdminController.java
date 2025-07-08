package com.feng.seckill.controller;

import com.feng.seckill.common.R;
import com.feng.seckill.pojo.dto.ActivityInfo;
import com.feng.seckill.service.SeckillActivityService;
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
public class AdminController {
    @Resource
    private SeckillActivityService seckillActivityService;

    // 1.创建秒杀活动
    @PostMapping("/createSeckill")
    public R createSeckill(@RequestBody ActivityInfo activityInfo) {
        boolean result = seckillActivityService.createSeckill(activityInfo);
        return R.success().setData("msg", "创建成功");
    }
}
