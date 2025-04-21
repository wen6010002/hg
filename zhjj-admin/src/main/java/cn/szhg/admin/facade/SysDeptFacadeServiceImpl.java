package cn.szhg.admin.facade;

import cn.szhg.admin.domain.entity.convertor.SysDeptConvertor;
import cn.szhg.admin.domain.entity.SysDept;
import cn.szhg.admin.domain.service.SysDeptService;
import cn.szhg.admin.infrastructure.exception.AdminErrorCode;
import cn.szhg.api.admin.request.DeptPageQueryRequest;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.base.entity.TreeNode;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-14 14:45
 */
@DubboService(version = "1.0.0", interfaceClass = SysDeptFacadeService.class)
public class SysDeptFacadeServiceImpl implements SysDeptFacadeService {

    @Autowired
    private SysDeptService sysDeptService;

    @Override
    public SingleResponse<DeptInfo> getDeptInfo(String deptId) {
        SysDept sysDept = sysDeptService.getById(deptId);
        if (sysDept == null) {
            return SingleResponse.fail(AdminErrorCode.DEPT_NOT_FOUND);
        }
        return SingleResponse.of(SysDeptConvertor.INSTANCE.mapToVo(sysDept));
    }

    @Override
    public SingleResponse<TreeNode> getDeptTree(String deptId) {
        return null;
    }


    public SingleResponse<TreeNode> getDeptTree() {
        List<SysDept> sysDepts = sysDeptService.list();
        if (sysDepts == null || sysDepts.isEmpty()) {
            return SingleResponse.of(new TreeNode("0", "根节点", new ArrayList<>()));
        }
        return null;
    }

    //从数据库中获取的结果构建树形结构
    public List<TreeNode> buildTree(List<SysDept> treeNodes) {
        Map<String, TreeNode> map = new HashMap<>();
        for (SysDept treeNode : treeNodes) {
            map.put(treeNode.getId(), new TreeNode(treeNode.getId(), treeNode.getName(), new ArrayList<>()));
        }
        List<TreeNode> root = new ArrayList<>();
        for (SysDept treeNode : treeNodes) {
            String parentId = treeNode.getParentId();
            if (parentId == null || parentId.isEmpty() || !map.containsKey(parentId)) {
                root.add(new TreeNode(treeNode.getId(), treeNode.getName(), new ArrayList<>()));
            } else {
                TreeNode parent = map.get(parentId);
                if (parent != null) {

                }
            }
        }
        return root;

    }

    @Override
    public PageResponse<TreeNode> pageQuery(DeptPageQueryRequest request) {
        return null;
    }
}
