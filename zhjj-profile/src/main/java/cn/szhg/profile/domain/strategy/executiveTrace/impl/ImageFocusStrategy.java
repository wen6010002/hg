package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.executiveTrace.ImageDataVO;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 审像集中度策略
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class ImageFocusStrategy implements ClueModelStrategy<ImageDataVO> {

    private final AllClueFacadeService allClueFacadeService;

    @Override
    public ImageDataVO processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getImageFocusOverview(clueId, modelType.getCode()).getData();
    }

    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.IMAGE_FOCUS;
    }
}