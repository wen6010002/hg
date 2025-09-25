package cn.szhg.profile.domain.strategy.supervise.impl;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.service.SuperviseFacadeService;
import cn.szhg.profile.domain.enums.politicalPortrait.ModuleTypeEnums;
import cn.szhg.profile.domain.strategy.supervise.SupervisionStatisticsStrategy;
import jodd.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 专项监督-发现问题策略
 *
 * @author jinwuang
 */
@Component
@RequiredArgsConstructor
public class PatrolIssueStrategy implements SupervisionStatisticsStrategy {

    private final SuperviseFacadeService superviseFacadeService;

    @Override
    public int getStatisticsCount(String groupName, String unitName, TimeCondition timeCondition) {
        return superviseFacadeService.getPatrolReportIssueNum(groupName, unitName, timeCondition).getData();
    }

    @Override
    public boolean supports(String module) {
        return StringUtil.equals(module, ModuleTypeEnums.ZXJD_FXWT.getCode());
    }
}