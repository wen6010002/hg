package cn.szhg.admin.facade;

import cn.szhg.admin.domain.service.SysRoleService;
import cn.szhg.admin.infrastructure.exception.AdminErrorCode;
import cn.szhg.api.admin.request.RolePageQueryRequest;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.api.admin.service.SysRoleFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * 角色服务实现类
 *
 * @author 30597
 * @since 2025-04-17 14:25
 */
@Slf4j
@DubboService(version = "1.0.0")
public class SysRoleFacadeServiceImpl implements SysRoleFacadeService {

    @Autowired
    private SysRoleService sysRoleService;


    @Override
    public MultiResponse<RoleInfo> getRoleInfoByUserId(String userId) {
        log.info("查询用户ID为{}的角色信息", userId);
        // 1.根据用户ID查询角色信息
        List<RoleInfo> roleInfos = sysRoleService.getRolesByUserId(userId);
        // 目前先返回空结果
        return MultiResponse.of(roleInfos);
    }

    @Override
    public MultiResponse<RoleInfo> getRoleInfoByUsername(String username) {
        log.info("查询用户名为{}的角色信息", username);
        // 1.根据用户名查询角色信息
        List<RoleInfo> roleInfos = sysRoleService.getRolesByUsername(username);
        return MultiResponse.of(roleInfos);
    }


    @Override
    public SingleResponse<RoleInfo> getRoleInfoById(String roleId) {
        log.info("查询角色ID为{}的角色信息", roleId);
        // 查询角色信息
        RoleInfo roleInfo = sysRoleService.findById(roleId);
        if (roleInfo == null) {
            log.warn("未找到ID为{}的角色信息", roleId);
            return SingleResponse.fail(AdminErrorCode.ROLE_NOT_FOUND);
        }
        // 转换为VO对象
        return SingleResponse.of(roleInfo);
    }

    @Override
    public PageResponse<RoleInfo> pageQuery(RolePageQueryRequest request) {
        return sysRoleService.pageQuery(request);
    }

    @Override
    public SingleResponse<Boolean> updateUserRoles(String userId, List<String> roleIds){
        boolean result = sysRoleService.updateUserRoles(userId, roleIds);
        return SingleResponse.of(result);
    }
}
