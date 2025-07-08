package com.feng.hotparams.config;

import com.alibaba.csp.sentinel.slots.block.RuleConstant;
import com.alibaba.csp.sentinel.slots.block.flow.param.ParamFlowItem;
import com.alibaba.csp.sentinel.slots.block.flow.param.ParamFlowRule;
import com.alibaba.csp.sentinel.slots.block.flow.param.ParamFlowRuleManager;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import java.util.Collections;

/**
 * @version 1.0
 * @Author
 * @Date 2025/7/8 17:47
 * @注释
 */
@Configuration
public class SentinelHotParamsRules {
    @PostConstruct
    public void init() {
        // 添加热点参数规则
        initHotParamsRules();
    }

    private void initHotParamsRules() {
        // 创建热点参数规则
        ParamFlowRule rule = new ParamFlowRule("hotResource")
                .setParamIdx(1)          // 参数索引（从0开始）
                .setCount(10)            // 全局默认阈值（QPS）
                .setDurationInSec(1)     // 统计窗口时长（秒）
                .setControlBehavior(RuleConstant.CONTROL_BEHAVIOR_DEFAULT); // 流控效果

        // 添加参数例外项（如特定商品ID放宽阈值）
        ParamFlowItem item = new ParamFlowItem()
                .setObject("520")    // goodsId = 520 放宽
                .setCount(50);       // 例外阈值 qps50
        rule.setParamFlowItemList(Collections.singletonList(item));

        // 加载规则
        ParamFlowRuleManager.loadRules(Collections.singletonList(rule));
    }
}
