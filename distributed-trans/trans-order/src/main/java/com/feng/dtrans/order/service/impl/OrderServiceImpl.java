package com.feng.dtrans.order.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feng.dtrans.order.dao.OrderDao;
import com.feng.dtrans.order.entity.Order;
import com.feng.dtrans.order.service.OrderService;
import org.springframework.stereotype.Service;

/**
 * (Order)表服务实现类
 *
 * @author makejava
 * @since 2025-03-09 16:59:29
 */
@Service("orderService")
public class OrderServiceImpl extends ServiceImpl<OrderDao, Order> implements OrderService {

}

