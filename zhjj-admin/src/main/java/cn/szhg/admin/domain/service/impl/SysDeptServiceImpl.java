package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.entity.SysDept;
import cn.szhg.admin.domain.entity.convertor.SysDeptConvertor;
import cn.szhg.admin.domain.service.SysDeptService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysDeptMapper;
import cn.szhg.api.admin.request.DeptPageQueryRequest;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.base.entity.TreeNode;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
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
            map.put(treeNode.getId(), new TreeNode(treeNode.getId(), treeNode.getName(), new ArrayList<>()));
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
    public List<SysDept> getByUserId(String userId) {
        return this.baseMapper.getByUserId(userId);
    }

    @Override
    public PageResponse<DeptInfo> pageQuery(DeptPageQueryRequest request) {
        if (request.getCurrentPage() <= 0 || request.getPageSize() <= 0) {
            return PageResponse.empty();
        }
        Page<SysDept> page = new Page<>(request.getCurrentPage(), request.getPageSize());
        SysDept query = SysDeptConvertor.INSTANCE.mapToEntity(request);
        QueryWrapper<SysDept> queryWrapper = new QueryWrapper<>(query);
        Page<SysDept> sysDeptPage = this.baseMapper.selectPage(page, queryWrapper);
        return PageResponse.of(SysDeptConvertor.INSTANCE.mapToVo(sysDeptPage.getRecords()), (int) sysDeptPage.getTotal(), request.getPageSize(), request.getCurrentPage());
    }
}




