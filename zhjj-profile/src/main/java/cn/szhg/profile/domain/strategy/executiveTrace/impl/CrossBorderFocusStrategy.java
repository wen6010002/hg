package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.overview.CrossCheckSplashedVo;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 电商查验集中度策略
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class CrossBorderFocusStrategy implements ClueModelStrategy<CrossCheckSplashedVo> {

    private final AllClueFacadeService allClueFacadeService;

    @Override
    public CrossCheckSplashedVo processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getBorderFocusOverview(clueId, modelType.getCode()).getData();
    }

    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.CROSS_BORDER_FOCUS;
    }
}