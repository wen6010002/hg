package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.DisclosureWorkDetailVo;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 主动披露稽查策略实现类
 * 实现线索模型处理策略接口，处理主动披露稽查相关的线索数据。
 * 用于获取主动披露稽查的概览详情数据
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class DisclosureWorkStrategy implements ClueModelStrategy<DisclosureWorkDetailVo> {

    private final AllClueFacadeService allClueFacadeService;

    /**
     * 处理主动披露稽查线索数据
     * 根据线索ID和模型类型获取主动披露稽查的概览详情数据
     *
     * @param clueId 线索ID
     * @param modelType 模型类型
     * @return 主动披露稽查概览详情数据对象
     */
    @Override
    public DisclosureWorkDetailVo processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getDisclosureDataOverview(clueId, modelType.getCode()).getData();
    }

    /**
     * 获取策略支持的模型类型
     * 返回主动披露稽查模型类型
     *
     * @return DISCLOSURE_WORK模型类型
     */
    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.DISCLOSURE_WORK;
    }
}