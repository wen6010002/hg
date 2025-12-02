package cn.szhg.api.admin.service;

import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.response.data.UserDeptInfo;
import cn.szhg.api.admin.response.data.UserDeptRelation;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.base.entity.TreeNode;
import cn.szhg.base.response.MultiResponse;

import java.util.List;

/**
 * 用户部门关系服务接口
 * <p>
 * 管理用户与部门之间的多对多关系，支持一个用户归属多个部门（主部门+兼职部门）。
 * 提供用户-部门关联查询、部门人员查询、审批树构建等功能。
 * </p>
 *
 * @author 30597
 * @since 2025-04-30 15:20
 */
public interface SysUserDeptFacadeService {

    /**
     * 根据用户ID获取该用户所属的所有部门信息
     * <p>
     * 查询用户关联的所有部门（包括主部门和兼职部门）。
     * 用于用户详情展示、权限计算、数据权限过滤等场景。
     * </p>
     *
     * @param userId 用户唯一标识ID，不能为空
     * @return 包含部门信息列表的响应对象
     *         返回用户所属的所有部门，包含部门基本信息
     * @apiNote 支持一个用户归属多个部门的业务场景
     * @since 2025-04-30
     */
    MultiResponse<DeptInfo> getDeptsByUserId(String userId);

    /**
     * 根据部门ID获取该部门下的所有用户信息
     * <p>
     * 查询指定部门的所有成员用户（包括主职和兼职人员）。
     * 用于部门人员管理、组织架构展示等场景。
     * </p>
     *
     * @param deptId 部门唯一标识ID，不能为空
     * @return 包含用户信息列表的响应对象
     *         返回部门下的所有用户，包含用户基本信息
     * @apiNote 返回结果包含该部门的正式成员和兼职成员
     * @since 2025-04-30
     */
    MultiResponse<UserInfo> getUsersByDeptId(String deptId);


    /**
     * 批量查询多个部门的用户关联信息
     * <p>
     * 根据部门ID列表，批量查询这些部门的用户关系。
     * 返回用户-部门的关联关系信息，用于批量数据处理、报表统计等场景。
     * </p>
     *
     * @param deptIds 部门ID列表，不能为空
     * @return 包含用户部门关系信息的响应对象
     *         返回用户与部门的关联数据，包含用户ID、部门ID、是否主部门等信息
     * @apiNote 用于批量查询和统计分析场景
     * @since 2025-04-30
     */
    MultiResponse<UserDeptInfo> getUserDeptsByDeptIds(List<String> deptIds);


    /**
     * 根据用户ID获取该用户的审批流程组织树
     * <p>
     * 构建用户所在部门的审批层级结构树，用于流程审批、组织架构可视化等场景。
     * 审批树通常从用户所在部门开始，向上级部门递归构建，包含审批人信息。
     * </p>
     *
     * @param userId 用户唯一标识ID，不能为空
     * @return 包含审批组织树的响应对象
     *         返回树形结构，节点包含：部门信息、审批人信息、上下级关系
     * @apiNote 用于OA流程审批、组织架构可视化等业务场景
     * @since 2025-04-30
     */
    MultiResponse<TreeNode> getCheckUser(String userId);

    /**
     * 获取系统中所有的用户-部门关联关系
     * <p>
     * 查询系统中所有用户与部门的关联关系数据。
     * 用于数据同步、全量导出、权限计算等场景。
     * </p>
     *
     * @return 包含所有用户部门关系的响应对象
     *         返回完整的用户-部门关联关系列表，包含用户ID、部门ID、是否主部门等
     * @apiNote 数据量可能较大，建议在必要时使用，或结合分页查询
     * @since 2025-04-30
     */
    MultiResponse<UserDeptRelation> getAllUserDeptRelations();
}
