package com.feng.mapper;

import com.feng.entity.Test;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/8/24
 */
public interface TestMapper {
    List<Test> getAllTests();

    void insertBatch(@Param("tests") List<Test> tests);
}
