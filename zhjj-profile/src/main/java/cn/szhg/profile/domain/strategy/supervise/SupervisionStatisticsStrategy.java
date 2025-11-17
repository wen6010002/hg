package cn.szhg.profile.domain.strategy.supervise;

import cn.szhg.api.oa.request.TimeCondition;

/**
 * 监督统计策略接口
 * 定义监督统计策略模式的接口，用于处理不同监督模块的统计逻辑，
 * 包括政治监督、日常监督、专项监督等
 *
 * @author jinwuang
 */
public interface SupervisionStatisticsStrategy {

    /**
     * 获取监督统计数量
     * 根据组名、单位名和时间条件统计监督数据
     *
     * @param groupName 组名称
     * @param unitName  单位名称
     * @param timeCondition 时间条件（开始日期、结束日期等）
     * @return 统计数量结果
     */
    int getStatisticsCount(String groupName, String unitName, TimeCondition timeCondition);

    /**
     * 判断策略是否支持指定模块
     * 用于策略选择器根据模块类型选择合适的策略实现
     *
     * @param module 模块名称
     * @return 是否支持该模块（true表示支持，false表示不支持）
     */
    boolean supports(String module);
}