package com.feng.seckill.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feng.seckill.pojo.ActGoods;
import com.feng.seckill.pojo.SeckillActivity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * (SeckillAcivity)表数据库访问层
 *
 * @author makejava
 * @since 2025-07-08 10:14:20
 */
@Mapper
public interface SeckillActivityDao extends BaseMapper<SeckillActivity> {

}

