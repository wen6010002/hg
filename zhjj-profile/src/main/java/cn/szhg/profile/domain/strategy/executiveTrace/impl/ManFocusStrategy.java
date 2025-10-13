package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.executiveTrace.CheckFocusDataVO;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 查验集中度模型策略
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class ManFocusStrategy implements ClueModelStrategy<CheckFocusDataVO> {

    private final AllClueFacadeService allClueFacadeService;

    @Override
    public CheckFocusDataVO processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getCheckFocusOverview(clueId, modelType.getCode()).getData();
    }

    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.MAN_FOCUS;
    }
}