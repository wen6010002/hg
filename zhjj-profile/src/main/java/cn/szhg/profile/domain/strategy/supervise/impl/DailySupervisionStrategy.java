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
 * 日常监督策略实现类
 * 实现监督统计策略接口，处理日常监督相关的统计逻辑。
 * 支持处理日常监督建议书、意见回复、监督报告等多种文件类型
 *
 * @author jinwuang
 */
@Component
@RequiredArgsConstructor
public class DailySupervisionStrategy implements SupervisionStatisticsStrategy {

    private final SuperviseFacadeService superviseFacadeService;

    /**
     * 日常监督支持的文件类型列表
     * 包括监督建议书、意见回复、监督报告、重点跟踪、督导协议、其他方式等
     */
    private static final List<String> RCJD_FILE_TYPE_LIST = CollUtil.newArrayList(
            ModuleTypeEnums.RCJD_JDJYS.getCode(),
            ModuleTypeEnums.RCJD_JDJYH.getCode(),
            ModuleTypeEnums.RCJD_JDBG.getCode(),
            ModuleTypeEnums.RCJD_ZDYT.getCode(),
            ModuleTypeEnums.RCJD_DYZXT.getCode(),
            ModuleTypeEnums.RCJD_QTFS.getCode()
    );

    /**
     * 当前处理的模块类型
     */
    private String currentModule;

    /**
     * 获取日常监督统计数量
     * 根据文件类型、组名、单位名和时间条件查询日常监督的统计数据
     *
     * @param groupName 组名称
     * @param unitName 单位名称
     * @param timeCondition 时间条件（开始日期、结束日期等）
     * @return 日常监督统计数量
     */
    @Override
    public int getStatisticsCount(String groupName, String unitName, TimeCondition timeCondition) {
        return superviseFacadeService.getRcjdLogsMessageReportNumByFileType(
                FileTypeEnums.getValueByLikeType(currentModule), groupName, unitName, timeCondition).getData();
    }

    /**
     * 判断策略是否支持指定模块
     * 检查模块是否在日常监督支持的文件类型列表中
     *
     * @param module 模块名称
     * @return 是否支持该模块
     */
    @Override
    public boolean supports(String module) {
        this.currentModule = module;
        return RCJD_FILE_TYPE_LIST.contains(module);
    }
}