package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysDept;
import cn.szhg.base.entity.TreeNode;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @author 30597
 * @description 针对表【sys_dept】的数据库操作Service
 * @createDate 2025-04-14 10:40:50
 */
public interface SysDeptService extends IService<SysDept> {

    List<TreeNode> getAllDeptTreeList();

    List<SysDept> getPaiZhuJiJianDeptInfos();

    List<SysDept> getPaiZhuJianDuGuanLiDeptInfos();

    /**
     * 根据部门ID获取sort字段
     * @param deptIds 部门ID列表
     * @return sort字段
     */
    List<SysDept> getSortByIds(List<String> deptIds);

    /**
     * 根据部门名称获取id
     */
    String getDeptIdByName(String name);

    /**
     * 获取部门列表
     */
    List<SysDept> getDeptList();

    /**
     * 科室数统计
     * 统计符合条件的叶子节点科室总数
     *
     * @return 科室总数
     */
    Long getTotalDeptCount();
}
