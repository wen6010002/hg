package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.executiveTrace.ImageDataVO;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 审像集中度策略实现类
 * 实现线索模型处理策略接口，处理审像集中度相关的线索数据。
 * 用于获取审像集中度的统计数据
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class ImageFocusStrategy implements ClueModelStrategy<ImageDataVO> {

    private final AllClueFacadeService allClueFacadeService;

    /**
     * 处理审像集中度线索数据
     * 根据线索ID和模型类型获取审像集中度的统计数据
     *
     * @param clueId 线索ID
     * @param modelType 模型类型
     * @return 审像集中度数据对象
     */
    @Override
    public ImageDataVO processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getImageFocusOverview(clueId, modelType.getCode()).getData();
    }

    /**
     * 获取策略支持的模型类型
     * 返回审像集中度模型类型
     *
     * @return IMAGE_FOCUS模型类型
     */
    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.IMAGE_FOCUS;
    }
}