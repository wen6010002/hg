package cn.szhg.profile.lianzheng.service;


import cn.szhg.base.entity.TreeNode;
import cn.szhg.profile.lianzheng.domain.entity.SysUserSyn;
import cn.szhg.profile.lianzheng.vo.UserNumInDeptVO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

/**
 * 干部廉政档案-服务接口
 *
 * @author jinwuang
 */
public interface LianzhengService {

    /**
     * 干部廉政档案-获取单位列表
     */
    List<TreeNode> getDeptTree();

    /**
     * 干部廉政档案-分页查询
     *
     * @param page 分页参数
     * @param code 关号
     * @param name 姓名
     */
    Page<SysUserSyn> getPeopleInfoByDept(Page<SysUserSyn> page, String code, String name);

    /**
     * 干部廉政档案-搜索(按部门搜索)统计
     *
     * @param deptId 部门Id
     */
    UserNumInDeptVO getPeopleInfoByDeptStatics(String deptId);
}
