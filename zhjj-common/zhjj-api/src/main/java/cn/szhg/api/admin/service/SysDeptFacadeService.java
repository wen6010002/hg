package cn.szhg.api.admin.service;

import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.response.data.DeptTreeInfo;
import cn.szhg.base.entity.TreeNode;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;

import java.util.List;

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
     * 获取部门树
     *
     * @return 部门树
     */
    MultiResponse<TreeNode> getDeptTree();

    /**
     * 获取派驻纪检组部门信息
     * @return 派驻纪检组部门信息
     */
    MultiResponse<DeptInfo> getPaiZhuJiJianDeptInfos();

    /**
     * 获取派驻监督管理部门信息
     */
    MultiResponse<DeptInfo> getPaiZhuJianDuGuanLiDeptInfos();

    /**
     * 获取部门列表
     * @return 部门列表
     */
    MultiResponse<DeptInfo> getDeptList();



    /**
     * 根据部门ID获取sort字段
     * @param deptIds 部门ID列表
     * @return sort字段
     */
    MultiResponse<DeptInfo> getSortByIds(List<String> deptIds);

    /**
     * 根据部门名称获取id
     */
    SingleResponse<String> getDeptIdByName(String name);

    /**
     * 获取部门列表和人数
     */
    MultiResponse<DeptTreeInfo> getDeptListAndNum();
}
