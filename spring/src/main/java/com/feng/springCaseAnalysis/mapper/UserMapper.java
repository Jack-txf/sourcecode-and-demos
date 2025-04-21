package com.feng.springCaseAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feng.springCaseAnalysis.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/21 10:37
 * @注释
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
}
