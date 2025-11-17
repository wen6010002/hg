package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.overview.CrossCheckSplashedVo;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 电商查验集中度策略实现类
 * 实现线索模型处理策略接口，处理电商跨境查验集中度相关的线索数据。
 * 用于获取电商查验集中度的统计概览数据
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class CrossBorderFocusStrategy implements ClueModelStrategy<CrossCheckSplashedVo> {

    private final AllClueFacadeService allClueFacadeService;

    /**
     * 处理电商查验集中度线索数据
     * 根据线索ID和模型类型获取电商跨境查验集中度的概览数据
     *
     * @param clueId 线索ID
     * @param modelType 模型类型
     * @return 电商查验集中度概览数据对象
     */
    @Override
    public CrossCheckSplashedVo processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getBorderFocusOverview(clueId, modelType.getCode()).getData();
    }

    /**
     * 获取策略支持的模型类型
     * 返回电商跨境查验集中度模型类型
     *
     * @return CROSS_BORDER_FOCUS模型类型
     */
    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.CROSS_BORDER_FOCUS;
    }
}