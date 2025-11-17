package cn.szhg.profile.domain.strategy.personal.impl;

import cn.szhg.profile.domain.enums.personal.GptType;
import cn.szhg.profile.domain.strategy.personal.Strategy;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * GPT信息获取策略工厂
 * 工厂类用于管理和获取不同GPT类型对应的策略实现，
 * 采用策略模式隔离不同的GPT信息获取逻辑
 *
 * @author jinwuang
 */
@Service
public class GptStrategyFactory {

    /**
     * 存储GPT类型与策略实现的映射关系
     */
    private final Map<String, Strategy> strategyMap = new ConcurrentHashMap<String, Strategy>();

    /**
     * 根据GPT类型获取对应的策略实现
     * 策略的键由GPT类型编码 + "GptStrategy"组成
     *
     * @param type GPT类型枚举
     * @return 对应的策略实现
     * @throws UnsupportedOperationException 当找不到对应策略时抛出
     */
    public Strategy getStrategy(GptType type) {
        Strategy strategy = strategyMap.get(type.getCode() + "GptStrategy");
        if (strategy != null) {
            return strategy;
        } else {
            throw new UnsupportedOperationException(
                    "No Strategy Found With type : " + type);
        }
    }
}
