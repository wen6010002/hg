package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.entity.SysDept;
import cn.szhg.admin.domain.service.SysDeptService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysDeptMapper;
import cn.szhg.api.admin.response.data.DeptTreeInfo;
import cn.szhg.base.entity.TreeNode;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author 30597
 * @description 针对表【sys_dept】的数据库操作Service实现
 * @createDate 2025-04-14 10:40:50
 */
@Service
public class SysDeptServiceImpl extends ServiceImpl<SysDeptMapper, SysDept>
        implements SysDeptService {


    @Override
    public List<TreeNode> getAllDeptTreeList() {
        List<SysDept> sysDepts = this.list();
        if (sysDepts == null || sysDepts.isEmpty()) {
            return new ArrayList<>();
        }
        return buildTree(sysDepts);
    }


    public List<TreeNode> buildTree(List<SysDept> treeNodes) {
        Map<String, TreeNode> map = new HashMap<>();
        for (SysDept treeNode : treeNodes) {
            map.put(treeNode.getId(), new TreeNode(treeNode.getId(), treeNode.getName(), "dept", new ArrayList<>()));
        }
        List<TreeNode> root = new ArrayList<>();
        for (SysDept treeNode : treeNodes) {
            if (StringUtils.isBlank(treeNode.getParentId()) || !map.containsKey(treeNode.getParentId())) {
                root.add(map.get(treeNode.getId()));
            } else {
                TreeNode parent = map.get(treeNode.getParentId());
                parent.getChildren().add(map.get(treeNode.getId()));
            }
        }
        return root;
    }

    @Override
    public List<SysDept> getPaiZhuJiJianDeptInfos() {

        return baseMapper.selectPaiZhuJiJianDeptInfos();
    }

    @Override
    public List<SysDept> getPaiZhuJianDuGuanLiDeptInfos() {
        return baseMapper.selectPaiZhuJianDuGuanLiDeptInfos();
    }

    @Override
    public List<SysDept> getDeptList() {
        return this.list();
    }

    @Override
    public List<SysDept> getSortByIds(List<String> deptIds) {
        return baseMapper.getSortByIds(deptIds);
    }

    @Override
    public String getDeptIdByName(String name) {
        LambdaQueryWrapper<SysDept> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(SysDept::getName, name);
        return this.getOne(lambdaQueryWrapper).getId();
    }

    @Override
    public List<DeptTreeInfo> getDeptListAndNum() {
        return baseMapper.getDeptListAndNum();
    }


}




