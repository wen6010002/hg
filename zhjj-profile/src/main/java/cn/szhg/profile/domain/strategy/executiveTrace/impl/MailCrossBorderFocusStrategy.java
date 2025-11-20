package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.executiveTrace.MailDataVO;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 邮件集中度策略
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class MailCrossBorderFocusStrategy implements ClueModelStrategy<MailDataVO> {

    private final AllClueFacadeService allClueFacadeService;

    @Override
    public MailDataVO processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getMailFocusOverview(clueId, modelType.getCode()).getData();
    }

    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.MAIL_CROSS_BORDER_FOCUS;
    }
}