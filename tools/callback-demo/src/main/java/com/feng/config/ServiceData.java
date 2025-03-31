package com.feng.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @version 1.0
 * @Author
 * @Date 2025/3/28 10:50
 * @注释
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ServiceData implements Serializable {
    private static final long serialVersionUID = 1L;

    private String serviceOrderDetailId;
    private int result;
}
