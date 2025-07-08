package com.feng.seckill.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feng.seckill.mapper.OrderTabDao;
import com.feng.seckill.pojo.OrderTab;
import com.feng.seckill.service.OrderTabService;
import org.springframework.stereotype.Service;

/**
 * (OrderTab)表服务实现类
 *
 * @author makejava
 * @since 2025-07-08 10:14:20
 */
@Service("orderTabService")
public class OrderTabServiceImpl extends ServiceImpl<OrderTabDao, OrderTab> implements OrderTabService {

}

