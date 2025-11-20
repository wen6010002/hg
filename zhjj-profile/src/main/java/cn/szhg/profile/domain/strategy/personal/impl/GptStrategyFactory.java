package cn.szhg.profile.domain.strategy.personal.impl;

import cn.szhg.profile.domain.enums.personal.GptType;
import cn.szhg.profile.domain.strategy.personal.Strategy;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 策略工厂
 *
 * @author jinwuang
 */
@Service
public class GptStrategyFactory {
    private final Map<String, Strategy> strategyMap = new ConcurrentHashMap<String, Strategy>();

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
