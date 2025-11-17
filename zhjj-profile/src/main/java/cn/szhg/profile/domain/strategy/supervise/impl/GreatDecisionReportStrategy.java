package cn.szhg.profile.domain.strategy.supervise.impl;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.service.SuperviseFacadeService;
import cn.szhg.profile.domain.enums.politicalPortrait.ModuleTypeEnums;
import cn.szhg.profile.domain.strategy.supervise.SupervisionStatisticsStrategy;
import jodd.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 政治监督-监督报告策略实现类
 * 实现监督统计策略接口，处理政治监督监督报告的统计逻辑。
 * 该策略负责统计政治监督监督报告的相关数据
 *
 * @author jinwuang
 */
@Component
@RequiredArgsConstructor
public class GreatDecisionReportStrategy implements SupervisionStatisticsStrategy {

    private final SuperviseFacadeService superviseFacadeService;

    /**
     * 获取政治监督-监督报告统计数量
     * 根据组名、单位名和时间条件查询政治监督报告的统计数据
     *
     * @param groupName 组名称
     * @param unitName 单位名称
     * @param timeCondition 时间条件（开始日期、结束日期等）
     * @return 政治监督报告的统计数量
     */
    @Override
    public int getStatisticsCount(String groupName, String unitName, TimeCondition timeCondition) {
        return superviseFacadeService.getGreatDecisionReportNum(groupName, unitName, timeCondition).getData();
    }

    /**
     * 判断策略是否支持指定模块
     * 检查模块是否为政治监督监督报告类型
     *
     * @param module 模块名称
     * @return 是否为政治监督报告模块
     */
    @Override
    public boolean supports(String module) {
        return StringUtil.equals(module, ModuleTypeEnums.ZZJD_JDBG.getCode());
    }
}