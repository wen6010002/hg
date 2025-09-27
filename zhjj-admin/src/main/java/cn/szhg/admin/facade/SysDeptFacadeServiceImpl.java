package cn.szhg.admin.facade;

import cn.szhg.admin.domain.entity.SysDept;
import cn.szhg.admin.domain.entity.convertor.SysDeptConvertor;
import cn.szhg.admin.domain.service.SysDeptService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.exception.AdminErrorCode;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.response.data.DeptTreeInfo;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.base.entity.TreeNode;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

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
        DeptInfo deptInfo = SysDeptConvertor.INSTANCE.mapToVo(sysDept);
        return SingleResponse.of(deptInfo);
    }

    @Override
    public MultiResponse<TreeNode> getDeptTree() {
        return MultiResponse.of(sysDeptService.getAllDeptTreeList());
    }

    @Override
    public MultiResponse<DeptInfo> getPaiZhuJiJianDeptInfos() {
        List<SysDept> sysDepts = sysDeptService.getPaiZhuJiJianDeptInfos();
        return MultiResponse.of(SysDeptConvertor.INSTANCE.mapToVo(sysDepts));
    }

    @Override
    public MultiResponse<DeptInfo> getPaiZhuJianDuGuanLiDeptInfos() {
        List<SysDept> sysDepts = sysDeptService.getPaiZhuJianDuGuanLiDeptInfos();
        return MultiResponse.of(SysDeptConvertor.INSTANCE.mapToVo(sysDepts));
    }


    @Override
    public MultiResponse<DeptInfo> getDeptList() {
        List<SysDept> sysDepts = sysDeptService.getDeptList();
        return MultiResponse.of(SysDeptConvertor.INSTANCE.mapToVo(sysDepts));
    }


    @Override
    public MultiResponse<DeptInfo> getSortByIds(List<String> deptIds) {
        List<SysDept> sysDepts = sysDeptService.getSortByIds(deptIds);
        return MultiResponse.of(SysDeptConvertor.INSTANCE.mapToVo(sysDepts));
    }

    @Override
    public SingleResponse<String> getDeptIdByName(String name) {
        return SingleResponse.of(sysDeptService.getDeptIdByName(name));
    }

    @Override
    public MultiResponse<DeptTreeInfo> getDeptListAndNum() {
        return MultiResponse.of(sysDeptService.getDeptListAndNum());
    }
}
