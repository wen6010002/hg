package cn.szhg.api.admin.service;

import cn.szhg.api.admin.request.RolePageQueryRequest;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;

/**
 * 角色服务接口
 *
 * @author 30597
 * @since 2025-04-17 14:25
 */
public interface SysRoleFacadeService {

    /**
     * 根据角色ID获取角色详细信息
     * <p>
     * 查询指定角色的完整信息，包括角色名称、编码、描述、状态等基础属性。
     * 用于角色详情展示、编辑表单回显等场景。
     * </p>
     *
     * @param roleId 角色唯一标识ID，不能为空
     * @return 包含角色详细信息的响应对象
     *         如果角色不存在，返回success=false的响应
     * @apiNote 支持通过Dubbo RPC调用
     * @since 2025-04-17
     */
    SingleResponse<RoleInfo> getRoleInfoById(String roleId);

    /**
     * 分页查询角色信息列表
     * <p>
     * 支持按条件分页查询系统中的角色数据。
     * 可按角色名称、编码、类型等条件进行模糊查询和分页。
     * 用于角色管理页面的列表展示。
     * </p>
     *
     * @param request 角色分页查询请求对象，包含：
     *                <ul>
     *                  <li>currentPage: 当前页码（从1开始）</li>
     *                  <li>pageSize: 每页记录数</li>
     *                  <li>其他查询条件：如角色名称、编码、类型等（可选）</li>
     *                </ul>
     * @return 包含分页数据的响应对象
     *         返回结果包含：当前页角色列表、总记录数、总页数等分页信息
     * @apiNote 用于角色管理页面的列表查询功能
     * @since 2025-04-17
     */
    PageResponse<RoleInfo> pageQuery(RolePageQueryRequest request);

    /**
     * 根据角色类型获取角色名称列表
     * <p>
     * 根据指定的角色类型，查询该类型下所有角色的名称。
     * 角色类型用于区分不同业务场景的角色，如：系统角色、业务角色、临时角色等。
     * 返回结果为角色名称的字符串列表，用于下拉框选择等场景。
     * </p>
     *
     * @param type 角色类型，不能为空
     *             常见类型示例："system"（系统角色）、"business"（业务角色）等
     * @return 包含角色名称列表的响应对象
     *         返回指定类型的所有角色名称
     * @apiNote 用于角色选择器、统计分析等场景
     * @since 2025-04-17
     */
    MultiResponse<String> getRoleListByType(String type);
}