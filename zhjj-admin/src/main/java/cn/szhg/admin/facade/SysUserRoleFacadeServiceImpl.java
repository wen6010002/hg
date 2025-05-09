package cn.szhg.admin.facade;

import cn.szhg.admin.domain.service.SysUserRoleService;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.api.admin.service.SysUserRoleFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * 用户-部门表(SysUserDept)表服务实现类
 *
 * @author 30597
 * @since 2025-04-14 15:03
 */
@DubboService(version = "1.0.0")
@Slf4j
public class SysUserRoleFacadeServiceImpl implements SysUserRoleFacadeService {

    @Autowired
    private SysUserRoleService sysUserRoleService;
    @Override
    public MultiResponse<RoleInfo> getRoleInfoByUserId(String userId) {
        log.info("查询用户ID为{}的角色信息", userId);
        // 1.根据用户ID查询角色信息
        List<RoleInfo> roleInfos = sysUserRoleService.getRolesByUserId(userId);
        // 目前先返回空结果
        return MultiResponse.of(roleInfos);
    }

    @Override
    public SingleResponse<Boolean> updateUserRoles(String userId, List<String> roleIds){
        boolean result = sysUserRoleService.updateUserRoles(userId, roleIds);
        return SingleResponse.of(result);
    }

}
