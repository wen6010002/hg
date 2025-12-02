package cn.szhg.api.admin.service;

import cn.szhg.api.admin.request.DeptPageQueryRequest;
import cn.szhg.api.admin.request.PermissionPageQueryRequest;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.response.data.PermissionInfo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;

import java.util.List;

/**
 * 权限服务接口
 *
 * @author 30597
 * @since 2025-04-18 14:25
 */
public interface SysPermissionFacadeService {
    /**
     * 分页查询权限信息列表
     * <p>
     * 支持按条件分页查询系统中的权限数据。
     * 权限是指系统中可控制的操作资源，通常与菜单、按钮等资源关联。
     * 支持按权限名称、权限编码等条件进行模糊查询和分页。
     * </p>
     *
     * @param request 权限分页查询请求对象，包含：
     *                <ul>
     *                  <li>currentPage: 当前页码（从1开始）</li>
     *                  <li>pageSize: 每页记录数</li>
     *                  <li>其他查询条件：如权限名称、编码等（可选）</li>
     *                </ul>
     * @return 包含分页数据的响应对象
     *         返回结果包含：当前页数据列表、总记录数、总页数等分页信息
     * @apiNote 用于权限管理页面的列表查询功能
     * @since 2025-04-18
     */
    PageResponse<PermissionInfo> pageQuery(PermissionPageQueryRequest request);

    /**
     * 根据权限ID获取权限详细信息
     * <p>
     * 查询指定权限的完整信息，包括权限名称、编码、描述、资源类型等。
     * 用于权限详情展示、编辑表单回显等场景。
     * </p>
     *
     * @param permissionId 权限唯一标识ID，不能为空
     * @return 包含权限详细信息的响应对象
     *         如果权限不存在，返回success=false的响应
     * @apiNote 支持通过Dubbo RPC调用
     * @since 2025-04-18
     */
    SingleResponse<PermissionInfo> getPermissionInfoById(String permissionId);
}
