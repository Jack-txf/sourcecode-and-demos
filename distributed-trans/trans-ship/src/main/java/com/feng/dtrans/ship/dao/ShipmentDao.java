package com.feng.dtrans.ship.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feng.dtrans.ship.entity.Shipment;
import org.apache.ibatis.annotations.Mapper;

/**
 * (Shipment)表数据库访问层
 *
 * @author makejava
 * @since 2025-03-09 16:50:29
 */
@Mapper
public interface ShipmentDao extends BaseMapper<Shipment> {
}

