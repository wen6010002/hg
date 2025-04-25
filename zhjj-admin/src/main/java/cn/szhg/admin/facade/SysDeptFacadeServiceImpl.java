package cn.szhg.admin.facade;

import cn.szhg.admin.domain.entity.convertor.SysDeptConvertor;
import cn.szhg.admin.domain.entity.SysDept;
import cn.szhg.admin.domain.service.SysDeptService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.exception.AdminErrorCode;
import cn.szhg.api.admin.request.DeptPageQueryRequest;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.base.entity.TreeNode;
import cn.szhg.base.response.MultiResponse;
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
    @Autowired
    private SysUserService sysUserService;

    @Override
    public SingleResponse<DeptInfo> getDeptInfo(String deptId) {
        SysDept sysDept = sysDeptService.getById(deptId);
        if (sysDept == null) {
            return SingleResponse.fail(AdminErrorCode.DEPT_NOT_FOUND);
        }
        return SingleResponse.of(SysDeptConvertor.INSTANCE.mapToVo(sysDept));
    }

    @Override
    public PageResponse<DeptInfo> pageQuery(DeptPageQueryRequest request) {
        //1, 获取部门消息
        return sysDeptService.pageQuery(request);
    }


    @Override
    public MultiResponse<TreeNode> getDeptTree() {
        return MultiResponse.of(sysDeptService.getAllDeptTreeList());
    }

    @Override
    public MultiResponse<DeptInfo> getDeptByUserId(String userId) {
        List<SysDept> sysDepts = sysDeptService.getByUserId(userId);
        if (sysDepts == null || sysDepts.isEmpty()) {
            return MultiResponse.of(new ArrayList<>());
        }
        return MultiResponse.of(SysDeptConvertor.INSTANCE.mapToVo(sysDepts));
    }

    @Override
    public MultiResponse<DeptInfo> getDeptByUsername(String username) {
        String userId = sysUserService.getUserIdByUsername(username);
        if (userId == null) {
            return MultiResponse.of(new ArrayList<>());
        }
        List<SysDept> sysDepts = sysDeptService.getByUserId(userId);
        if (sysDepts == null || sysDepts.isEmpty()) {
            return MultiResponse.of(new ArrayList<>());
        }
        return MultiResponse.of(SysDeptConvertor.INSTANCE.mapToVo(sysDepts));
    }
}
