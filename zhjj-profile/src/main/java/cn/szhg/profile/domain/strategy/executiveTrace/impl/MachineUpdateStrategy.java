package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.MachineRevertDetailVo;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 审像退改策略实现类
 * 实现线索模型处理策略接口，处理审像退改相关的线索数据。
 * 用于获取审像退改的详细数据列表
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class MachineUpdateStrategy implements ClueModelStrategy<List<MachineRevertDetailVo>> {

    private final AllClueFacadeService allClueFacadeService;

    /**
     * 处理审像退改线索数据
     * 根据线索ID和模型类型获取审像退改的详细数据列表
     *
     * @param clueId 线索ID
     * @param modelType 模型类型
     * @return 审像退改详细数据列表
     */
    @Override
    public List<MachineRevertDetailVo> processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getMachineRevertDetail(clueId, modelType.getCode()).getDatas();
    }

    /**
     * 获取策略支持的模型类型
     * 返回审像退改模型类型
     *
     * @return MACHINE_UPDATE模型类型
     */
    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.MACHINE_UPDATE;
    }
}