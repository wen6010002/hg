package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 电商查验时效策略
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class CrossPrescriptionStrategy implements ClueModelStrategy<List<CrossPrescriptionDetailResponseVo>> {

    private final AllClueFacadeService allClueFacadeService;

    @Override
    public List<CrossPrescriptionDetailResponseVo> processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getCrossPrescriptionModelOverview(clueId, modelType.getCode()).getDatas();
    }

    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.CROSS_PRESCRIPTION;
    }
}