package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.executiveTrace.CheckFocusDataVO;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 查验改派集中度策略
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class ModifyDistributionFocusStrategy implements ClueModelStrategy<CheckFocusDataVO> {

    private final AllClueFacadeService allClueFacadeService;

    @Override
    public CheckFocusDataVO processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getModifyFocusOverview(clueId, modelType.getCode()).getData();
    }

    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.MODIFY_DISTRIBUTION_FOCUS;
    }
}