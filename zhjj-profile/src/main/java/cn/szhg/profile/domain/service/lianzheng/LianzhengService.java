package cn.szhg.profile.domain.service.lianzheng;


import cn.szhg.base.entity.TreeNode;
import cn.szhg.api.admin.response.data.SysUserSynVO;
import cn.szhg.api.admin.response.data.UserNumInDeptVO;
import cn.szhg.api.admin.request.LianzhengRequest;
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
     * @return 分页查询结果
     */
    Page<SysUserSynVO> queryPage(LianzhengRequest request);

    /**
     * 根据部门ID获取该部门的人员信息统计
     *
     * @param deptId 部门ID
     * @return 部门人员信息统计结果
     */
    UserNumInDeptVO getCountByDept(String deptId);
}
