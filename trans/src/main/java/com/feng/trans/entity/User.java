package com.feng.trans.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * (User)表实体类
 *
 * @author makejava
 * @since 2025-01-21 15:21:50
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User{
    //用户ID
    @TableId(type = IdType.AUTO)
    private Integer uid;
    
    private String name;
    
    private Integer age;
}

