package cn.szhg.admin.facade;

import cn.szhg.api.admin.request.DeptPageQueryRequest;
import cn.szhg.api.admin.response.data.UserDeptInfo;
import cn.szhg.api.admin.service.SysUserDeptFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;
import org.apache.dubbo.config.annotation.DubboService;

/**
 * 用户-部门表(SysUserDept)表服务实现类
 *
 * @author 30597
 * @since 2025-04-14 15:03
 */
@DubboService(version = "1.0.0")
public class SysUserDeptFacadeServiceImpl implements SysUserDeptFacadeService {
    @Override
    public SingleResponse<UserDeptInfo> getUserDeptInfo(String userId, String deptId) {
        return null;
    }

    @Override
    public MultiResponse<UserDeptInfo> getUserDeptInfoByUserId(String userId) {
        return null;
    }

    @Override
    public MultiResponse<UserDeptInfo> getUserDeptInfoByDeptId(String deptId) {
        return null;
    }

    @Override
    public PageResponse<UserDeptInfo> pageQuery(DeptPageQueryRequest request) {
        return null;
    }
}
