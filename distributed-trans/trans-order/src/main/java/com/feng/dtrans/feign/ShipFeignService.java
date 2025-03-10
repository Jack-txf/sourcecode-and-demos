package com.feng.dtrans.feign;

import com.feng.dtrans.order.entity.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/3/10 10:58
 * @注释 快递的feign接口
 */
@FeignClient(name = "trans-ship")
public interface ShipFeignService {
    /** feign @RequestParam 的注意事项
     *
     *  在使用 @RequestParam 注解的时候，value 值必须设置，如下：
     *x @PostMapping(value = "/hello2")
     *  BetaDto hello2(@RequestParam(“name1”)  String name1);
     *
     *  如果接口有且只有一个参数，并且该参数是 key/value 类型，则无需为该参数设置 @RequestParam 注解，如下：
     *x @PostMapping(value = "/hello2")
     *  BetaDto hello2(String name1);
     *
     *  接口存在多个参数（key/value、Json 对象）的时候，每个 key/value 类型的参数必须显示的指定 @RequestParam 注解，且必须设置对应的 value
     *x @PostMapping(value = "/hello2")
     *  BetaDto hello2(@RequestParam(“name1”) String name1, RequestParam(“name2”) String name2, BetaDto betaDto);
     */
    @PostMapping("/ship/createShip")
    R createShip(@RequestParam(value = "orderId") String orderId);
}
