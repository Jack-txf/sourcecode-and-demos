package com.feng.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/8/24
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Test implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer kid;
    private Integer a;
    private Integer b;
    private Integer c;
    private Integer od;
    private Integer oe;
    private Integer of;
    private String title;
}
