package cn.szhg.profile.domain.service.lianzheng;


import cn.szhg.base.entity.TreeNode;
import cn.szhg.profile.vo.lianzheng.SysUserSynVO;
import cn.szhg.profile.vo.lianzheng.UserNumInDeptVO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

/**
 * 干部廉政档案-服务接口
 *
 * @author jinwuang
 */
public interface LianzhengService {

    /**
     * 获取部门树结构数据
     * 优先从缓存中获取，缓存未命中时构建部门树并写入缓存
     *
     * @return 部门树结构列表，包含各部门人员数量信息
     */
    List<TreeNode> getDeptTree();

    /**
     * 分页查询用户信息
     *
     * @param page  分页参数对象
     * @param code  用户编码（可选查询条件）
     * @param name  用户姓名（可选查询条件）
     * @return 分页查询结果
     */
    Page<SysUserSynVO> queryPage(Page<SysUserSynVO> page, String code, String name);

    /**
     * 根据部门ID获取该部门的人员信息统计
     *
     * @param deptId 部门ID
     * @return 部门人员信息统计结果
     */
    UserNumInDeptVO getCountByDept(String deptId);
}
