package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.executiveTrace.TravelDataVO;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 车道集中度策略实现类
 * 实现线索模型处理策略接口，处理车道集中度相关的线索数据。
 * 用于获取车道集中度的旅行数据
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class DrivewayFocusStrategy implements ClueModelStrategy<TravelDataVO> {

    private final AllClueFacadeService allClueFacadeService;

    /**
     * 处理车道集中度线索数据
     * 根据线索ID和模型类型获取车道集中度的旅行数据
     *
     * @param clueId 线索ID
     * @param modelType 模型类型
     * @return 车道集中度旅行数据对象
     */
    @Override
    public TravelDataVO processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getDriveFocusDataOverview(clueId, modelType.getCode()).getData();
    }

    /**
     * 获取策略支持的模型类型
     * 返回车道集中度模型类型
     *
     * @return DRIVEWAY_FOCUS模型类型
     */
    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.DRIVEWAY_FOCUS;
    }
}