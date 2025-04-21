package com.feng.springCaseAnalysis.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/21 10:29
 * @注释
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("user_tab")
public class User {
    @TableId(type = IdType.AUTO)
    private Integer id;

    private String name;

    private BigDecimal account;
}
