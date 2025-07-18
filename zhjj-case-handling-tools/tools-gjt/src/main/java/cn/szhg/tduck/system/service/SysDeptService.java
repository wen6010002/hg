//package cn.szhg.tduck.system.service;
//
//import cn.szhg.tduck.system.entity.SysDeptEntity;
//import cn.szhg.tduck.system.vo.TreeSelectVO;
//import com.baomidou.mybatisplus.extension.service.IService;
//
//
//import java.util.List;
//
///**
// * 部门管理 服务层
// *
// * @author smalljop
// */
//public interface SysDeptService extends IService<SysDeptEntity> {
//
//    /**
//     * 查询部门管理数据
//     *
//     * @param dept 查询条件
//     * @return 部门列表
//     */
//    List<SysDeptEntity> getDeptList(SysDeptEntity dept);
//
//    /**
//     * 保存部门
//     *
//     * @param dept 部门
//     * @return 结果
//     */
//    int saveDept(SysDeptEntity dept);
//
//    /**
//     * 修改部门
//     *
//     * @param dept 部门
//     * @return 结果
//     */
//    int updateDept(SysDeptEntity dept);
//
//    /**
//     * 查询部门是否存在用户
//     *
//     * @param deptId 部门ID
//     * @return 结果 true 存在 false 不存在
//     */
//    boolean checkDeptExistUser(String deptId);
//
//    /**
//     * 校验部门名称是否唯一
//     *
//     * @param dept 部门信息
//     * @return 结果
//     */
//    String checkDeptNameUnique(SysDeptEntity dept);
//
//    /**
//     * 根据角色ID查询该角色有的部门列表信息
//     *
//     * @param roleId 角色ID
//     * @return 选中部门列表
//     */
//    List<String> getDeptListByRoleId(String roleId);
//
//    /**
//     * 根据部门ID查询其所有正常状态的子部门数量
//     *
//     * @param deptId 部门ID
//     * @return 子部门数
//     */
//    int getNormalChildrenDeptById(String deptId);
//
//    /**
//     * 是否存在部门子节点
//     *
//     * @param deptId 部门ID
//     * @return 结果
//     */
//    boolean hasChildByDeptId(String deptId);
//
//    /**
//     * 根据部门id获取其子部门Id列表
//     *
//     * @param deptId 部门Id
//     * @return 子部门Id
//     */
//    List<String> getChildrenDeptIdList(String deptId);
//
//    /**
//     * 构建前端所需要的部门树结构
//     *
//     * @param depts 部门列表
//     * @return 部门树结构
//     */
//    List<TreeSelectVO> buildDeptTreeSelect(List<SysDeptEntity> depts);
//
//}
