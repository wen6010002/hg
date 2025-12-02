package cn.szhg.api.admin.service;

import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;

import java.util.List;

/**
 * 用户角色关系服务接口
 * <p>
 * 管理用户与角色之间的多对多关系。
 * 一个用户可以拥有多个角色，通过角色获得相应的权限和菜单访问权限。
 * 提供用户角色查询和批量更新功能。
 * </p>
 *
 * @author 30597
 * @since 2025-04-30 15:20
 */
public interface SysUserRoleFacadeService {


    /**
     * 根据用户ID获取该用户拥有的所有角色信息
     * <p>
     * 查询用户关联的所有角色，包括角色的基本信息。
     * 用于用户详情展示、权限计算、角色管理等场景。
     * </p>
     *
     * @param userId 用户唯一标识ID，不能为空
     * @return 包含角色信息列表的响应对象
     *         返回用户关联的所有角色，包含角色名称、编码、类型等信息
     * @apiNote 用于用户角色展示和权限验证
     * @since 2025-04-30
     */
    MultiResponse<RoleInfo> getRoleInfoByUserId(String userId);

    /**
     * 更新用户的角色配置（批量设置）
     * <p>
     * 为指定用户重新分配角色，覆盖该用户原有的所有角色配置。
     * 操作流程：
     * <ol>
     *   <li>删除该用户现有的所有角色关联</li>
     *   <li>批量插入新的用户-角色关联关系</li>
     * </ol>
     * 该操作具有事务性，要么全部成功，要么全部失败。
     * </p>
     *
     * @param userId  用户唯一标识ID，不能为空
     * @param roleIds 角色ID列表，可以为空（表示清空该用户的所有角色）
     * @return 包含操作结果的响应对象
     *         返回true表示更新成功，false表示更新失败
     * @apiNote 用于用户管理页面的角色分配功能，操作具有事务性
     * @since 2025-04-30
     */
    SingleResponse<Boolean> updateUserRoles(String userId, List<String> roleIds);
}
