package cn.szhg.profile.domain.strategy.supervise;

import cn.szhg.api.oa.request.TimeCondition;

/**
 * 监督统计策略接口
 * 用于处理不同模块的监督统计逻辑
 *
 * @author jinwuang
 */
public interface SupervisionStatisticsStrategy {

    /**
     * 获取统计数量
     *
     * @param groupName 组名称
     * @param unitName  单位名称
     * @param timeCondition 时间条件
     * @return 统计数量
     */
    int getStatisticsCount(String groupName, String unitName, TimeCondition timeCondition);

    /**
     * 支持的模块类型
     *
     * @param module 模块名称
     * @return 是否支持
     */
    boolean supports(String module);
}