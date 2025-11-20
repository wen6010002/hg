package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.MachineRevertDetailVo;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 审像退改策略
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class MachineUpdateStrategy implements ClueModelStrategy<List<MachineRevertDetailVo>> {

    private final AllClueFacadeService allClueFacadeService;

    @Override
    public List<MachineRevertDetailVo> processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getMachineRevertDetail(clueId, modelType.getCode()).getDatas();
    }

    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.MACHINE_UPDATE;
    }
}