package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.executiveTrace.ImageDataVO;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 机检连续直放策略实现类
 * 实现线索模型处理策略接口，处理机检连续直放相关的线索数据。
 * 用于获取机检连续直放的统计数据
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class MachineReleaseContinuouslyStrategy implements ClueModelStrategy<ImageDataVO> {

    private final AllClueFacadeService allClueFacadeService;

    /**
     * 处理机检连续直放线索数据
     * 根据线索ID和模型类型获取机检连续直放的统计数据
     *
     * @param clueId 线索ID
     * @param modelType 模型类型
     * @return 机检连续直放数据对象
     */
    @Override
    public ImageDataVO processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getMaReleaseOverview(clueId, modelType.getCode()).getData();
    }

    /**
     * 获取策略支持的模型类型
     * 返回机检连续直放模型类型
     *
     * @return MACHINE_RELEASE_CONTINUOUSLY模型类型
     */
    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.MACHINE_RELEASE_CONTINUOUSLY;
    }
}