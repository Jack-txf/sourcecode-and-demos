package com.feng.dtrans.feign;

import com.feng.dtrans.order.entity.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/3/10 10:58
 * @注释 库存的feign接口
 */
@FeignClient(value = "trans-inventory")
public interface InventoryFeignService {
    @PostMapping("/subInventory")
    R subInventory(@RequestParam Integer goodsId, @RequestParam Integer num);
}
