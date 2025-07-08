package com.feng.seckill.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feng.seckill.pojo.Goods;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * (GoodsTab)表数据库访问层
 *
 * @author makejava
 * @since 2025-07-08 10:14:20
 */
@Mapper
public interface GoodsTabDao extends BaseMapper<Goods> {


    void updateStockBatch(@Param("goods") List<Goods> goods);
}

