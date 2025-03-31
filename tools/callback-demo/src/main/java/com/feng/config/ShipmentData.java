package com.feng.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * @version 1.0
 * @Author
 * @Date 2025/3/28 10:46
 * @注释
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShipmentData implements Serializable {
    private static final long serialVersionUID = 1L;

    private String shipmentSn;
    private String shipmentName;
    private List<String> orderDetailIds;
}
