package com.feng.seckill.pojo;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * (OrderTab)表实体类
 *
 * @author makejava
 * @since 2025-07-08 10:14:20
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("order_tab")
public class OrderTab implements Serializable {
    private static final long serialVersionUID = 1L;
//订单ID
    private String orderId;
//该订单用户
    private String username;
//相关信息
    private String info;
//订单状态 0-待支付 1-处理中 2-已支付 3-超时关闭
    private Integer orderStatus;

    private Date createTime;

    private Date modifyTime;
}

