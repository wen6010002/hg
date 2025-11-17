package cn.szhg.profile.domain.strategy.executiveTrace.impl;

import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.executiveTrace.MailDataVO;
import cn.szhg.profile.domain.enums.executiveTrace.ClueModelType;
import cn.szhg.profile.domain.strategy.executiveTrace.ClueModelStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 邮件集中度策略实现类
 * 实现线索模型处理策略接口，处理邮件集中度相关的线索数据。
 * 用于获取邮件集中度的统计数据
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class MailCrossBorderFocusStrategy implements ClueModelStrategy<MailDataVO> {

    private final AllClueFacadeService allClueFacadeService;

    /**
     * 处理邮件集中度线索数据
     * 根据线索ID和模型类型获取邮件集中度的统计数据
     *
     * @param clueId 线索ID
     * @param modelType 模型类型
     * @return 邮件集中度数据对象
     */
    @Override
    public MailDataVO processClueData(String clueId, ClueModelType modelType) {
        return allClueFacadeService.getMailFocusOverview(clueId, modelType.getCode()).getData();
    }

    /**
     * 获取策略支持的模型类型
     * 返回邮件集中度模型类型
     *
     * @return MAIL_CROSS_BORDER_FOCUS模型类型
     */
    @Override
    public ClueModelType getSupportedModelType() {
        return ClueModelType.MAIL_CROSS_BORDER_FOCUS;
    }
}