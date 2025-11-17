package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 电商查验时效策略实现类
 * 实现线索模型处理策略接口，处理电商查验时效相关的线索数据。
 * 用于获取电商查验时效的详细数据列表
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class CrossPrescriptionStrategy implements ClueModelStrategy<List<CrossPrescriptionDetailResponseVo>> {

    private final AllClueFacadeService allClueFacadeService;

    /**
     * 处理电商查验时效线索数据
     * 根据线索ID和模型类型获取电商查验时效的详细数据列表
     *
     * @param clueId 线索ID
     * @param modelType 模型类型
     * @return 电商查验时效详细数据列表
     */
    @Override
    public List<CrossPrescriptionDetailResponseVo> processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getCrossPrescriptionModelOverview(clueId, modelType.getCode()).getDatas();
    }

    /**
     * 获取策略支持的模型类型
     * 返回电商查验时效模型类型
     *
     * @return CROSS_PRESCRIPTION模型类型
     */
    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.CROSS_PRESCRIPTION;
    }
}