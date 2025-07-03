package com.feng.protect.boot1.config;

import com.alibaba.csp.sentinel.slots.block.RuleConstant;
import com.alibaba.csp.sentinel.slots.block.degrade.DegradeRule;
import com.alibaba.csp.sentinel.slots.block.degrade.DegradeRuleManager;
import com.alibaba.csp.sentinel.slots.block.flow.FlowRule;
import com.alibaba.csp.sentinel.slots.block.flow.FlowRuleManager;
import com.alibaba.csp.sentinel.slots.block.flow.param.ParamFlowItem;
import com.alibaba.csp.sentinel.slots.block.flow.param.ParamFlowRule;
import com.alibaba.csp.sentinel.slots.block.flow.param.ParamFlowRuleManager;
import com.feng.protect.boot1.pojo.Goods;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @Description: 限流规则定义
 * @Author: txf
 * @Date: 2025/3/12
 */
@Configuration
public class LimitConfig {

    private static final Map<String, Goods> goodsMap = new ConcurrentHashMap<>();
    static {
        goodsMap.put("1", new Goods("华为手机", new AtomicInteger(100)));
        goodsMap.put("2", new Goods("小米手机", new AtomicInteger(100)));
        goodsMap.put("3", new Goods("苹果手机", new AtomicInteger(100)));
    }
    public static Goods getGoods(String goodsId) {
        return goodsMap.get(goodsId);
    }

    @PostConstruct
    public void initMethod() {
        // initFlowRules();
        // initDegradeRules();
        // initParamFlowRules();
    }

    // public void initFlowRules() {
    //     List<FlowRule> rules = new ArrayList<>();
    //
    //     FlowRule rule = new FlowRule();
    //     rule.setResource("seckill");         // 资源名称（与@SentinelResource的value对应）
    //     rule.setGrade(RuleConstant.FLOW_GRADE_QPS);  // 限流类型：QPS
    //     rule.setCount(1);                   // 阈值：每秒最多100次请求
    //     rule.setControlBehavior(RuleConstant.CONTROL_BEHAVIOR_DEFAULT); // 直接拒绝
    //     rules.add(rule);
    //
    //     FlowRuleManager.loadRules(rules);     // 加载规则
    // }
    //
    // public void initDegradeRules() {
    //     List<DegradeRule> rules = new ArrayList<>();
    //
    //     DegradeRule rule = new DegradeRule();
    //     rule.setResource("seckill");
    //     rule.setGrade(RuleConstant.DEGRADE_GRADE_EXCEPTION_RATIO); // 按异常比例熔断
    //     rule.setCount(0.5);                   // 阈值：异常比例超过50%
    //     rule.setTimeWindow(10);                // 熔断时间窗口（秒）
    //     rule.setMinRequestAmount(10);          // 最小请求数（10次以上触发统计）
    //
    //     rules.add(rule);
    //     DegradeRuleManager.loadRules(rules);
    // }

    /*
    public String buy(@PathVariable("goodsId") String userId,
                      @PathVariable("goodsId") String goodsId,
                      @PathVariable("num") Integer num) {
        ..........
    }
     */
    // public void initParamFlowRules() {
    //     ParamFlowRule rule = new ParamFlowRule("seckill")
    //             .setParamIdx(1)                   // 参数索引（1代表第二个参数goodsId）
    //             .setGrade(RuleConstant.FLOW_GRADE_QPS)
    //             .setCount(1);                    // 单个商品每秒最多50次请求
    //
    //     // 特殊商品独立限流（如爆款商品2）-- 每秒一次
    //     ParamFlowItem item = new ParamFlowItem().setObject("2").setCount(1);
    //     rule.setParamFlowItemList(Collections.singletonList(item));
    //
    //     ParamFlowRuleManager.loadRules(Collections.singletonList(rule));
    // }
}
