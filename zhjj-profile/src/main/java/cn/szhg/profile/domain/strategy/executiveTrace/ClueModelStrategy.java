package cn.szhg.profile.domain.strategy.executiveTrace;

import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;

/**
 * 线索模型处理策略接口
 * 定义线索模型处理策略模式的接口，用于处理不同类型的线索模型数据，
 * 支持多种模型类型的策略实现，如查验集中度、电商查验等
 *
 * @param <T> 处理结果的数据类型
 * @author jinwuang
 */
public interface ClueModelStrategy<T> {

    /**
     * 处理线索模型数据
     * 根据线索ID和模型类型调用相应的服务获取处理结果
     *
     * @param clueId    线索ID
     * @param modelType 模型类型枚举
     * @return 处理结果数据（泛型类型T）
     */
    T processClueData(String clueId, ClueModelType modelType);

    /**
     * 获取策略支持的模型类型
     * 用于策略工厂根据模型类型选择合适的策略实现
     *
     * @return 策略支持的模型类型
     */
    ClueModelType getSupportedModelType();
}