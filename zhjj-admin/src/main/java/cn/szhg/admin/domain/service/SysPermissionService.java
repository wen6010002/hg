package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysPermission;
import cn.szhg.admin.domain.entity.request.PermissionCreateRequest;
import cn.szhg.admin.domain.entity.request.PermissionPageQueryRequest;
import cn.szhg.admin.domain.entity.request.PermissionUpdateRequest;
import cn.szhg.api.admin.response.data.PermissionInfo;
import cn.szhg.base.response.PageResponse;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 权限表 服务接口
 */
public interface SysPermissionService extends IService<SysPermission> {

    /**
     * 分页查询权限信息（本地Controller使用）
     *
     * @param request 查询请求
     * @return 分页结果
     */
    PageResponse<SysPermission> pageQuery(PermissionPageQueryRequest request);

    /**
     * 分页查询权限信息（Facade RPC使用）
     *
     * @param request 查询请求
     * @return 分页结果
     */
    PageResponse<PermissionInfo> pageQuery(cn.szhg.api.admin.request.PermissionPageQueryRequest request);

    /**
     * 创建权限
     *
     * @param request 创建请求
     * @return 权限ID
     */
    String createPermission(PermissionCreateRequest request);

    /**
     * 更新权限
     *
     * @param request 更新请求
     * @return 是否成功
     */
    boolean updatePermission(PermissionUpdateRequest request);

    /**
     * 删除权限（逻辑删除）
     *
     * @param id 权限ID
     * @return 是否成功
     */
    boolean deletePermission(String id);
}