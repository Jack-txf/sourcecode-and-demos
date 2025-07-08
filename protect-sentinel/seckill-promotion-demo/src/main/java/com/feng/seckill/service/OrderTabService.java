package com.feng.seckill.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feng.seckill.pojo.OrderTab;
import com.feng.seckill.pojo.dto.SeckillDto;

/**
 * (OrderTab)表服务接口
 *
 * @author makejava
 * @since 2025-07-08 10:14:20
 */
public interface OrderTabService extends IService<OrderTab> {

    String seckillOrder(SeckillDto seckillDto);
}

