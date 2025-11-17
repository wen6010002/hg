package cn.szhg.profile.domain.strategy.supervise;

import cn.szhg.api.oa.request.TimeCondition;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 监督统计策略上下文类
 * 实现策略模式的上下文角色，用于管理所有监督统计策略实现，
 * 并根据模块类型选择合适的策略执行统计操作
 *
 * @author jinwuang
 */
@Component
@RequiredArgsConstructor
public class SupervisionStatisticsContext {

    /**
     * 所有监督统计策略实现列表
     */
    private final List<SupervisionStatisticsStrategy> strategies;

    /**
     * 获取指定模块的监督统计数量
     * 根据模块名称从策略列表中找到合适的策略实现，然后执行统计操作。
     * 使用策略模式隔离不同监督类型的统计逻辑
     *
     * @param module 模块名称（如政治监督、日常监督等）
     * @param groupName 组名称
     * @param unitName 单位名称
     * @param timeCondition 时间条件（开始日期、结束日期等）
     * @return 统计数量，如果找不到合适策略则返回0
     */
    public int getStatisticsCount(String module, String groupName, String unitName, TimeCondition timeCondition) {
        return strategies.stream()
                .filter(strategy -> strategy.supports(module))
                .findFirst()
                .map(strategy -> strategy.getStatisticsCount(groupName, unitName, timeCondition))
                .orElse(0);
    }
}