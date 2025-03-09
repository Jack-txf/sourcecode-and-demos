package com.feng.dtrans.ship.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feng.dtrans.ship.dao.ShipmentDao;
import com.feng.dtrans.ship.entity.Shipment;
import com.feng.dtrans.ship.service.ShipmentService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

/**
 * (Shipment)表服务实现类
 *
 * @author makejava
 * @since 2025-03-09 16:50:37
 */
@Service("shipmentService")
public class ShipmentServiceImpl extends ServiceImpl<ShipmentDao, Shipment> implements ShipmentService {

}
