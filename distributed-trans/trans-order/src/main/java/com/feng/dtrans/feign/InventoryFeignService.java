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
    @PostMapping("/inventory/subInventory") // 这个路径是被controller的mapping路径加上的 【必须要写全】
    R subInventory(@RequestParam(value = "goodsId") Integer goodsId, @RequestParam(value = "num") Integer num);
}
