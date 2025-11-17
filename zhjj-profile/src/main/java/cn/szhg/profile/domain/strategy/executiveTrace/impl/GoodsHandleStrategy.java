package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.smartbrain.entity.GoodsHandleDetailEntity;
import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 物品处置策略实现类
 * 实现线索模型处理策略接口，处理物品处置相关的线索数据。
 * 用于获取物品处置的详细数据列表
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class GoodsHandleStrategy implements ClueModelStrategy<List<GoodsHandleDetailEntity>> {

    private final AllClueFacadeService allClueFacadeService;

    /**
     * 处理物品处置线索数据
     * 根据线索ID和模型类型获取物品处置的详细数据列表
     *
     * @param clueId 线索ID
     * @param modelType 模型类型
     * @return 物品处置详细数据列表
     */
    @Override
    public List<GoodsHandleDetailEntity> processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getGoodsHandleDataOverview(clueId, modelType.getCode()).getDatas();
    }

    /**
     * 获取策略支持的模型类型
     * 返回物品处置模型类型
     *
     * @return GOODS_HANDLE模型类型
     */
    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.GOODS_HANDLE;
    }
}