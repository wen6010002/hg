package cn.szhg.api.admin.service;

import cn.szhg.api.admin.response.data.DeptInfo;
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
     * 根据部门ID获取部门详细信息
     * <p>
     * 查询指定部门的完整信息，包括部门名称、上级部门、排序号等基础字段。
     * 用于部门详情展示、编辑表单回显等场景。
     * </p>
     *
     * @param deptId 部门唯一标识ID，不能为空
     * @return 包含部门详细信息的响应对象
     *         如果部门不存在，返回success=false的响应
     * @apiNote 该接口支持通过Dubbo RPC调用
     * @since 2025-04-14
     */
    SingleResponse<DeptInfo> getDeptInfo(String deptId);


    /**
     * 获取完整的部门组织树结构
     * <p>
     * 返回系统中所有部门的树形层级结构，从根部门开始递归构建。
     * 用于组织架构展示、部门选择器等场景。
     * </p>
     *
     * @return 包含部门树节点的响应对象
     *         树节点包含：id（部门ID）、name（部门名称）、children（子部门列表）
     * @apiNote 返回的树结构已按照sort字段排序
     * @since 2025-04-14
     */
    MultiResponse<TreeNode> getDeptTree();

    /**
     * 获取所有派驻纪检组部门信息列表
     * <p>
     * 查询系统中标记为"派驻纪检组"类型的所有部门信息。
     * 派驻纪检组是指派驻到各海关单位的纪检监察组。
     * </p>
     *
     * @return 包含派驻纪检组部门信息的响应对象
     *         返回部门列表，每个部门包含基本信息和业务属性
     * @apiNote 用于纪检监察业务场景，筛选特定类型部门
     * @since 2025-04-14
     */
    MultiResponse<DeptInfo> getPaiZhuJiJianDeptInfos();

    /**
     * 获取所有派驻监督管理部门信息列表
     * <p>
     * 查询系统中负责派驻监督管理工作的部门信息。
     * 监督管理部门负责对派驻纪检组进行统筹管理和业务指导。
     * </p>
     *
     * @return 包含派驻监督管理部门信息的响应对象
     *         返回部门列表，用于监督管理业务流程
     * @apiNote 用于监督管理模块的部门筛选功能
     * @since 2025-04-14
     */
    MultiResponse<DeptInfo> getPaiZhuJianDuGuanLiDeptInfos();

    /**
     * 批量获取部门的排序字段信息
     * <p>
     * 根据提供的部门ID列表，批量查询这些部门的sort排序字段。
     * 用于部门列表排序、批量导出等场景。
     * </p>
     *
     * @param deptIds 部门ID列表，不能为空
     * @return 包含部门信息的响应对象，主要包含部门ID和对应的sort值
     *         返回结果顺序与输入ID列表顺序可能不一致
     * @apiNote 仅返回包含sort字段的部门基本信息
     * @since 2025-04-14
     */
    MultiResponse<DeptInfo> getSortByIds(List<String> deptIds);

    /**
     * 根据部门名称精确查询部门ID
     * <p>
     * 通过部门名称反查部门的唯一标识ID。
     * 用于外部系统集成、数据导入时的部门匹配等场景。
     * </p>
     *
     * @param name 部门名称，需完全匹配，不能为空
     * @return 包含部门ID的响应对象
     *         如果找不到匹配的部门，返回空或失败响应
     * @apiNote 建议使用精确的部门全称进行查询
     * @since 2025-04-14
     */
    SingleResponse<String> getDeptIdByName(String name);

    /**
     * 获取系统中所有部门的列表信息
     * <p>
     * 返回系统中所有部门的完整信息列表（非树形结构）。
     * 用于部门选择下拉框、批量操作、数据导出等场景。
     * </p>
     *
     * @return 包含所有部门信息的响应对象
     *         返回扁平化的部门列表，已按sort字段排序
     * @apiNote 如需树形结构，请使用getDeptTree()方法
     * @since 2025-04-14
     */
    MultiResponse<DeptInfo> getDeptList();
}
