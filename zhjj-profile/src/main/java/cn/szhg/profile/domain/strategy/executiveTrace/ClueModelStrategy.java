package cn.szhg.profile.domain.strategy.executiveTrace;

import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;

/**
 * 线索模型处理策略接口
 * 用于处理不同类型的线索模型数据
 *
 * @param <T> 返回数据类型
 * @author jinwuang
 */
public interface ClueModelStrategy<T> {

    /**
     * 根据线索ID和模型类型处理线索数据
     *
     * @param clueId    线索ID
     * @param modelType 模型类型
     * @return 处理结果
     */
    T processClueData(String clueId, ClueModelType modelType);

    /**
     * 获取策略支持的模型类型
     *
     * @return 模型类型
     */
    ClueModelType getSupportedModelType();
}