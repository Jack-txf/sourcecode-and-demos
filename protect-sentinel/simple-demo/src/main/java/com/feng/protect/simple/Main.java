package com.feng.protect.simple;

import com.alibaba.csp.sentinel.Entry;
import com.alibaba.csp.sentinel.SphU;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.alibaba.csp.sentinel.slots.block.RuleConstant;
import com.alibaba.csp.sentinel.slots.block.flow.FlowRule;
import com.alibaba.csp.sentinel.slots.block.flow.FlowRuleManager;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author txf
 * @Date 2025/3/12 14:38
 * @version 1.0
 * @注释 测试类
 */
public class Main {
    public static void main(String[] args) {

        // 配置规则.
        initFlowRules();

        int i = 0;
        while ( ++i <= 100 ) {
            // 1.5.0 版本开始可以直接利用 try-with-resources 特性
            try (Entry entry = SphU.entry("HelloWorld")) {
                // 被保护的逻辑
                helloWorld(i);
                System.out.println("===========" + entry);
            } catch (BlockException ex) {
                // 处理被流控的逻辑
                System.out.println("blocked!" + i);
            }
        }
    }

    private static void initFlowRules(){
        List<FlowRule> rules = new ArrayList<>();
        FlowRule rule = new FlowRule();
        rule.setResource("HelloWorld");
        rule.setGrade(RuleConstant.FLOW_GRADE_QPS);
        // Set limit QPS to 20.
        rule.setCount(20);
        rules.add(rule);
        FlowRuleManager.loadRules(rules);
    }

    // value是资源的名字
    @SentinelResource(value = "HelloWorld")
    public static void helloWorld( int i) {
        // 资源中的逻辑
        System.out.println("hello world" + i);
    }
}
