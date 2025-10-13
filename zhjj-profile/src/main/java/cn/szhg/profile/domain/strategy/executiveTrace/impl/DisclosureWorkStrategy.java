package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.DisclosureWorkDetailVo;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 主动披露稽查策略
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class DisclosureWorkStrategy implements ClueModelStrategy<DisclosureWorkDetailVo> {

    private final AllClueFacadeService allClueFacadeService;

    @Override
    public DisclosureWorkDetailVo processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getDisclosureDataOverview(clueId, modelType.getCode()).getData();
    }

    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.DISCLOSURE_WORK;
    }
}