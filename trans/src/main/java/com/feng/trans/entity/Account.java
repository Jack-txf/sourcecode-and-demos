package com.feng.trans.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * (Account)表实体类
 *
 * @author makejava
 * @since 2025-01-21 15:21:49
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Account {
    //账户ID
    @TableId(type = IdType.AUTO)
    private Integer accountId;
    //用户ID，该账户属于哪个用户的
    private Integer uid;
    //账户金额,测试所以用int
    private Integer money;
}

