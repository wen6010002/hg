package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.executiveTrace.TravelDataVO;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 车道集中策略
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class DrivewayFocusStrategy implements ClueModelStrategy<TravelDataVO> {

    private final AllClueFacadeService allClueFacadeService;

    @Override
    public TravelDataVO processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getDriveFocusDataOverview(clueId, modelType.getCode()).getData();
    }

    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.DRIVEWAY_FOCUS;
    }
}