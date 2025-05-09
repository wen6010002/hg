package cn.szhg.admin.facade;


import cn.szhg.admin.domain.entity.SysPermission;
import cn.szhg.admin.domain.entity.convertor.SysPermissionConvertor;
import cn.szhg.admin.domain.service.SysPermissionService;
import cn.szhg.admin.domain.service.SysRolePermissionService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.exception.AdminErrorCode;
import cn.szhg.api.admin.request.PermissionPageQueryRequest;
import cn.szhg.api.admin.response.data.PermissionInfo;
import cn.szhg.api.admin.service.SysPermissionFacadeService;
import cn.szhg.api.admin.service.SysRolePermissionFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


/**
 * 权限服务实现类
 *
 * @author 30597
 * @since 2025-04-18 14:25
 */
@Slf4j
@Service
@DubboService(version = "1.0.0")
public class SysRolePermissionFacadeServiceImpl implements SysRolePermissionFacadeService {

    @Autowired
    private SysPermissionService sysPermissionService;
    @Autowired
    private SysRolePermissionService sysRolePermissionService;
    @Autowired
    private SysUserService sysUserService;



    @Override
    public MultiResponse<PermissionInfo> getPermissionInfoByUserId(String userId) {
        // 1.根据用户ID查询权限信息
        List<PermissionInfo> permissions = sysRolePermissionService.getPermissionsByUserId(userId);
        return MultiResponse.of(permissions);
    }

    @Override
    public MultiResponse<PermissionInfo> getPermissionInfoByRoleId(String roleId) {
        // 1.根据角色ID查询权限信息
        List<PermissionInfo> permissions = sysRolePermissionService.getPermissionsByRoleId(roleId);
        // 2.转换为VO对象
        return MultiResponse.of(permissions);
    }


    @Override
    public SingleResponse<Boolean> updateRolePermissions(String roleId, List<String> permissionIds) {
        // 1.更新角色权限
        boolean result = sysRolePermissionService.updateRolePermissions(roleId, permissionIds);
        return SingleResponse.of(result);
    }
}
