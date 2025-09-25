package cn.szhg.profile.domain.strategy.supervise.impl;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.service.SuperviseFacadeService;
import cn.szhg.profile.domain.enums.politicalPortrait.ModuleTypeEnums;
import cn.szhg.profile.domain.strategy.supervise.SupervisionStatisticsStrategy;
import jodd.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 政治监督-监督报告策略
 *
 * @author jinwuang
 */
@Component
@RequiredArgsConstructor
public class GreatDecisionReportStrategy implements SupervisionStatisticsStrategy {

    private final SuperviseFacadeService superviseFacadeService;

    @Override
    public int getStatisticsCount(String groupName, String unitName, TimeCondition timeCondition) {
        return superviseFacadeService.getGreatDecisionReportNum(groupName, unitName, timeCondition).getData();
    }

    @Override
    public boolean supports(String module) {
        return StringUtil.equals(module, ModuleTypeEnums.ZZJD_JDBG.getCode());
    }
}