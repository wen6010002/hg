package cn.szhg.profile.domain.service.lianzheng.impl;

import cn.hutool.core.util.StrUtil;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.base.entity.TreeNode;
import cn.szhg.profile.domain.constant.lianzheng.LianzhengConstant;
import cn.szhg.profile.domain.service.lianzheng.LianzhengService;
import cn.szhg.profile.infrastructure.cache.CacheTemplate;
import cn.szhg.profile.infrastructure.mysql.mapper.LianzhengMapper;
import cn.szhg.profile.vo.lianzheng.SysUserSynVO;
import cn.szhg.profile.vo.lianzheng.UserNumInDeptVO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 干部廉政档案-业务实现
 * 提供部门树构建、用户分页查询、部门人员统计等核心业务功能
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class LianzhengServiceImpl implements LianzhengService {

    private final LianzhengMapper lianzhengMapper;

    private final SysDeptFacadeService sysDeptFacadeService;

    private final CacheTemplate cacheTemplate;
    @Override
    public List<TreeNode> getDeptTree() {
        return cacheTemplate.getOrLoad(LianzhengConstant.DEPT_TREE_CACHE_KEY, this::loadDeptTreeData);
    }

    /**
     * 获取部门树数据
     * @return 部门树数据
     */
    private List<TreeNode> loadDeptTreeData() {
        // 查询用户数据
        List<SysUserSynVO> userList = lianzhengMapper.getUserSynList();

        // 4. 遍历用户，统计每个部门的人数
        Map<String, Integer> deptUserCountMap = new HashMap<>();
        for (SysUserSynVO user : userList) {
            String path = user.getPath();
            if (path != null && path.contains(LianzhengConstant.SPLIT)) {
                String[] ids = path.split(LianzhengConstant.SPLIT);
                for (String idStr : ids) {
                    if(StrUtil.isNotBlank(idStr)){
                        deptUserCountMap.put(idStr, deptUserCountMap.getOrDefault(idStr, 0) + 1);
                    }
                }
            }
        }
        List<DeptInfo> allDeptList = sysDeptFacadeService.getDeptList().getDatas();

        // 5. 构建最终的树结构
        return buildTree(allDeptList, deptUserCountMap, LianzhengConstant.DEPT_TREE_PARENT_ID);
    }

    /**
     * 使用全量部门列表和缓存好的用户数映射，构建树（内存操作，无DB查询）
     * 递归构建部门树结构，并在节点标签中包含部门人员数量
     *
     * @param allDeptList       所有部门信息列表
     * @param deptUserCountMap  部门ID与用户数量的映射关系
     * @param parentId          父级部门ID，用于筛选当前层级的部门
     * @return 构建完成的树节点列表
     */
    private List<TreeNode> buildTree(List<DeptInfo> allDeptList, Map<String, Integer> deptUserCountMap, String parentId) {
        return allDeptList.stream()
                .filter(dept -> Objects.equals(dept.getParentId(), parentId))
                // 按排序字段排序
                .sorted(Comparator.comparing(DeptInfo::getSort))
                .map(dept -> {
                    TreeNode node = new TreeNode();
                    node.setId(dept.getId());
                    Integer count = deptUserCountMap.getOrDefault(dept.getId(), 0);
                    node.setLabel(dept.getName() + LianzhengConstant.LEFT_BRACKET + count + LianzhengConstant.RIGHT_BRACKET);
                    // 递归构建子树（仍在内存中）
                    node.setChildren(buildTree(allDeptList, deptUserCountMap, dept.getId()));
                    return node;
                })
                .collect(Collectors.toList());
    }


    @Override
    public Page<SysUserSynVO> queryPage(Page<SysUserSynVO> page, String code, String name) {
        return lianzhengMapper.selectMyPage(page, code, name);
    }

    @Override
    public UserNumInDeptVO getCountByDept(String deptId){
        return  lianzhengMapper.getPeopleInfoByStatics(deptId);
    }

}
