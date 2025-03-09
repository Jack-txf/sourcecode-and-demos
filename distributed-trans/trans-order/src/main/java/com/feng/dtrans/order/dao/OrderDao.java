package com.feng.dtrans.order.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feng.dtrans.order.entity.Order;
import org.apache.ibatis.annotations.Mapper;


/**
 * (Order)表数据库访问层
 *
 * @author makejava
 * @since 2025-03-09 16:59:24
 */
@Mapper
public interface OrderDao extends BaseMapper<Order> {

}

