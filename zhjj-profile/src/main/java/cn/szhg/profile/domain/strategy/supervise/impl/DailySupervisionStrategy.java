package cn.szhg.profile.domain.strategy.supervise.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.service.SuperviseFacadeService;
import cn.szhg.profile.domain.enums.politicalPortrait.FileTypeEnums;
import cn.szhg.profile.domain.enums.politicalPortrait.ModuleTypeEnums;
import cn.szhg.profile.domain.strategy.supervise.SupervisionStatisticsStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 日常监督策略
 *
 * @author jinwuang
 */
@Component
@RequiredArgsConstructor
public class DailySupervisionStrategy implements SupervisionStatisticsStrategy {

    private final SuperviseFacadeService superviseFacadeService;

    private static final List<String> RCJD_FILE_TYPE_LIST = CollUtil.newArrayList(
            ModuleTypeEnums.RCJD_JDJYS.getCode(),
            ModuleTypeEnums.RCJD_JDJYH.getCode(),
            ModuleTypeEnums.RCJD_JDBG.getCode(),
            ModuleTypeEnums.RCJD_ZDYT.getCode(),
            ModuleTypeEnums.RCJD_DYZXT.getCode(),
            ModuleTypeEnums.RCJD_QTFS.getCode()
    );

    private String currentModule;

    @Override
    public int getStatisticsCount(String groupName, String unitName, TimeCondition timeCondition) {
        return superviseFacadeService.getRcjdLogsMessageReportNumByFileType(
                FileTypeEnums.getValueByLikeType(currentModule), groupName, unitName, timeCondition).getData();
    }

    @Override
    public boolean supports(String module) {
        this.currentModule = module;
        return RCJD_FILE_TYPE_LIST.contains(module);
    }
}