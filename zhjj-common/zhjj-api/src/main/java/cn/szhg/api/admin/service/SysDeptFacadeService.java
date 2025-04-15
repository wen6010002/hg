package cn.szhg.api.admin.service;

import cn.szhg.api.admin.request.DeptPageQueryRequest;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.base.entity.TreeNode;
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
    public SingleResponse<DeptInfo> getDeptInfo(String deptId);

    /**
     * 获取部门树
     *
     * @param deptId 部门ID
     * @return 部门树
     */
    public SingleResponse<TreeNode> getDeptTree(String deptId);


    /**
     * 获取部门树分页
     *
     * @param request 分页请求
     * @return 部门树分页
     */
    public PageResponse<TreeNode> pageQuery(DeptPageQueryRequest request);

}
