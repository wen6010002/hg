package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.smartbrain.entity.GoodsHandleDetailEntity;
import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 物品处置策略
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class GoodsHandleStrategy implements ClueModelStrategy<List<GoodsHandleDetailEntity>> {

    private final AllClueFacadeService allClueFacadeService;

    @Override
    public List<GoodsHandleDetailEntity> processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getGoodsHandleDataOverview(clueId, modelType.getCode()).getDatas();
    }

    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.GOODS_HANDLE;
    }
}