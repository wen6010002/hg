package cn.szhg.api.admin.service;

import cn.szhg.api.admin.request.DeptPageQueryRequest;
import cn.szhg.api.admin.request.UserPageQueryRequest;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.base.entity.TreeNode;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;

/**
 * 部门服务接口
 *
 * @author 30597
 * @since 2025-04-14 14:25
 */
public interface SysDeptFacadeService {

    /**
     * 获取部门信息
     *
     * @param deptId 部门ID
     * @return 部门信息
     */
    SingleResponse<DeptInfo> getDeptInfo(String deptId);

    /**
     * 分页获取部门信息
     *
     * @param request 用户查询请求
     * @return 用户信息列表
     */
    PageResponse<DeptInfo> pageQuery(DeptPageQueryRequest request);
    /**
     * 获取部门树
     *
     * @return 部门树
     */
    MultiResponse<TreeNode> getDeptTree();

    /**
     * 根据用户id获取部门信息
     *
     * @param userId 用户ID
     * @return 部门信息
     */
    MultiResponse<DeptInfo> getDeptByUserId(String userId);

    /**
     * 根据用户名获取部门信息
     *
     * @param username 用户名
     * @return 部门信息
     */
    MultiResponse<DeptInfo> getDeptByUsername(String username);


}
