package cn.szhg.api.admin.service;

import cn.hutool.core.io.resource.MultiFileResource;
import cn.szhg.api.admin.request.DeptPageQueryRequest;
import cn.szhg.api.admin.response.data.UserDeptInfo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;

/**
 *  用户部门信息服务接口
 *
 * @author 30597
 * @since 2025-04-14 14:29
 */
public interface SysUserDeptFacadeService {

    /**
     * 获取用户部门信息
     *
     * @param userId 用户ID
     * @param deptId 部门ID
     * @return 用户部门信息
     */
    public SingleResponse<UserDeptInfo> getUserDeptInfo(String userId, String deptId);

    /**
     * 获取用户部门信息
     *
     * @param userId 用户ID
     * @return 用户部门信息
     */
    public MultiResponse<UserDeptInfo> getUserDeptInfoByUserId(String userId);

    /**
     * 获取用户部门信息
     *
     * @param deptId 部门ID
     * @return 用户部门信息
     */
    public MultiResponse<UserDeptInfo> getUserDeptInfoByDeptId(String deptId);

    /**
     * 分页查询用户部门信息
     *
     * @param request 分页查询请求
     * @return 分页查询结果
     */
    public PageResponse<UserDeptInfo> pageQuery(DeptPageQueryRequest request);
}
