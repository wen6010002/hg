package cn.szhg.profile.domain.strategy.supervise;

import cn.szhg.api.oa.request.TimeCondition;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 监督统计策略上下文
 * 管理所有策略实现并选择合适的策略执行
 *
 * @author jinwuang
 */
@Component
@RequiredArgsConstructor
public class SupervisionStatisticsContext {

    private final List<SupervisionStatisticsStrategy> strategies;

    /**
     * 根据模块类型获取统计数量
     *
     * @param module 模块名称
     * @param groupName 组名称
     * @param unitName 单位名称
     * @param timeCondition 时间条件
     * @return 统计数量
     */
    public int getStatisticsCount(String module, String groupName, String unitName, TimeCondition timeCondition) {
        return strategies.stream()
                .filter(strategy -> strategy.supports(module))
                .findFirst()
                .map(strategy -> strategy.getStatisticsCount(groupName, unitName, timeCondition))
                .orElse(0);
    }
}