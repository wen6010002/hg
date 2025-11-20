package cn.szhg.profile.domain.strategy.executiveTrace;

import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 线索模型策略工厂
 * 用于根据模型类型获取对应的处理策略
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class ClueModelStrategyFactory {

    private final List<ClueModelStrategy<?>> strategies;

    private Map<ClueModelType, ClueModelStrategy<?>> strategyMap;

    /**
     * 根据模型类型获取对应策略
     *
     * @param modelType 模型类型
     * @return 对应的策略实现
     * @throws UnsupportedOperationException 当找不到对应策略时抛出
     */
    public ClueModelStrategy<?> getStrategy(ClueModelType modelType) {
        if (strategyMap == null) {
            initStrategyMap();
        }

        ClueModelStrategy<?> strategy = strategyMap.get(modelType);
        if (strategy != null) {
            return strategy;
        } else {
            throw new UnsupportedOperationException("No Strategy Found With modelType : " + modelType);
        }
    }

    /**
     * 根据模型编码获取对应策略（兼容旧接口）
     *
     * @param modelCode 模型编码
     * @return 对应的策略实现
     * @throws UnsupportedOperationException 当找不到对应策略时抛出
     */
    public ClueModelStrategy<?> getStrategy(String modelCode) {
        ClueModelType modelType = ClueModelType.fromCode(modelCode);
        if (modelType == null) {
            throw new UnsupportedOperationException("Unsupported modelCode : " + modelCode);
        }
        return getStrategy(modelType);
    }

    /**
     * 初始化策略映射表
     */
    private void initStrategyMap() {
        strategyMap = strategies.stream()
                .collect(Collectors.toMap(
                        ClueModelStrategy::getSupportedModelType,
                        Function.identity()
                ));
    }
}