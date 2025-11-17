package cn.szhg.profile.domain.strategy.executiveTrace;

import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 线索模型策略工厂类
 * 工厂类用于管理线索模型处理策略，支持按模型类型获取对应的策略实现。
 * 采用策略模式隔离不同线索模型的处理逻辑
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class ClueModelStrategyFactory {

    /**
     * 所有线索模型策略实现列表
     */
    private final List<ClueModelStrategy<?>> strategies;

    /**
     * 模型类型与策略实现的映射缓存
     */
    private Map<ClueModelType, ClueModelStrategy<?>> strategyMap;

    /**
     * 根据模型类型获取对应的策略实现
     * 使用懒加载初始化策略映射表，提高第一次访问的性能
     *
     * @param modelType 线索模型类型枚举
     * @return 对应模型类型的策略实现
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
     * 根据模型编码获取对应的策略实现
     * 支持字符串模型编码的查询，用于兼容旧接口
     *
     * @param modelCode 模型编码字符串
     * @return 对应模型编码的策略实现
     * @throws UnsupportedOperationException 当找不到对应策略或模型编码无效时抛出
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
     * 将所有策略实现按支持的模型类型映射到Map中，便于快速查询
     */
    private void initStrategyMap() {
        strategyMap = strategies.stream()
                .collect(Collectors.toMap(
                        ClueModelStrategy::getSupportedModelType,
                        Function.identity()
                ));
    }
}