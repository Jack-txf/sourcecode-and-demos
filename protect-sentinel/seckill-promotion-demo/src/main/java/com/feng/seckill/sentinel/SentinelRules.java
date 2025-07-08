package com.feng.seckill.sentinel;

import com.alibaba.csp.sentinel.slots.block.RuleConstant;
import com.alibaba.csp.sentinel.slots.block.flow.FlowRule;
import com.alibaba.csp.sentinel.slots.block.flow.FlowRuleManager;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

/**
 * @version 1.0
 * @Author
 * @Date 2025/7/8 14:00
 * @注释
 */
@Configuration
public class SentinelRules {
    @PostConstruct
    public void init() {
        initFlowRules();
    }

    public void initFlowRules() {
        List<FlowRule> rules = new ArrayList<>();

        FlowRule rule = new FlowRule();
        rule.setResource("seckillGood");         // 资源名称（与@SentinelResource的value对应）
        rule.setGrade(RuleConstant.FLOW_GRADE_QPS);  // 限流类型：QPS
        rule.setCount(700);                   // 阈值：每秒最多700次请求
        rule.setControlBehavior(RuleConstant.CONTROL_BEHAVIOR_DEFAULT); // 直接拒绝
        rules.add(rule);

        FlowRuleManager.loadRules(rules);
    }
}
