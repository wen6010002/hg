package cn.szhg.api.admin.service;

import cn.szhg.base.response.SingleResponse;

/**
 * 信息统计服务接口
 * <p>
 * 提供系统信息统计功能，包括人员数量统计和科室数量统计。
 * </p>
 *
 * @author 30597
 * @since 2025-12-19
 */
public interface InfoStatisticsFacadeService {

    /**
     * 全量人口统计
     * <p>
     * 统计系统中符合条件的用户总数。
     * 排除审计、虚拟、海关、挂职、中心、测试、管理员、热线、风险处置值班、审像等特殊用户。
     * 仅统计用户名以53开头的有效用户。
     * </p>
     *
     * @return 包含用户总数的响应对象
     * @apiNote 用于系统数据统计和报表展示
     * @since 2025-12-19
     */
    SingleResponse<Long> getTotalUserCount();

    /**
     * 科室数统计
     * <p>
     * 统计系统中符合条件的叶子节点科室总数。
     * 叶子节点科室是指没有下级部门的科室。
     * 排除临时、虚拟、停用、一级调研员等特殊科室。
     * </p>
     *
     * @return 包含科室总数的响应对象
     * @apiNote 用于组织架构统计和报表展示
     * @since 2025-12-19
     */
    SingleResponse<Long> getTotalDeptCount();
}
