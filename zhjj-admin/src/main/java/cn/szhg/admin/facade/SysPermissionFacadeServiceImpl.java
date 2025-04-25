package cn.szhg.admin.facade;


import cn.szhg.admin.domain.entity.SysPermission;
import cn.szhg.admin.domain.entity.convertor.SysPermissionConvertor;
import cn.szhg.admin.domain.service.SysPermissionService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.exception.AdminErrorCode;
import cn.szhg.api.admin.request.PermissionPageQueryRequest;
import cn.szhg.api.admin.response.data.PermissionInfo;
import cn.szhg.api.admin.service.SysPermissionFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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
public class SysPermissionFacadeServiceImpl implements SysPermissionFacadeService {

    @Autowired
    private SysPermissionService sysPermissionService;
    @Autowired
    private SysUserService sysUserService;


    @Override
    public MultiResponse<PermissionInfo> getPermissionInfoByUsername(String username){
        // 1.根据用户名查询用户信息
        String userId = sysUserService.getUserIdByUsername(username);
        if (userId == null) {
            return MultiResponse.of(new ArrayList<>());
        }
        // 2.根据用户ID查询权限信息
        List<PermissionInfo> permissions = sysPermissionService.getPermissionsByUserId(userId);
        return MultiResponse.of(permissions);
    }

    @Override
    public PageResponse<PermissionInfo> pageQuery(PermissionPageQueryRequest request) {
        return sysPermissionService.pageQuery(request);
    }

    @Override
    public MultiResponse<PermissionInfo> getPermissionInfoByUserId(String userId) {
        // 1.根据用户ID查询权限信息
        List<PermissionInfo> permissions = sysPermissionService.getPermissionsByUserId(userId);
        return MultiResponse.of(permissions);
    }

    @Override
    public MultiResponse<PermissionInfo> getPermissionInfoByRoleId(String roleId) {
        // 1.根据角色ID查询权限信息
        List<PermissionInfo> permissions = sysPermissionService.getPermissionsByRoleId(roleId);
        // 2.转换为VO对象
        return MultiResponse.of(permissions);
    }

    @Override
    public SingleResponse<PermissionInfo> getPermissionInfoById(String permissionId) {
        // 1.根据权限ID查询权限信息
        SysPermission permission = sysPermissionService.getById(permissionId);
        // 2.判断权限是否存在
        if (permission == null) {
            return SingleResponse.fail(AdminErrorCode.PERMISSION_NOT_FOUND);
        }
        return SingleResponse.of(SysPermissionConvertor.INSTANCE.mapToVo(permission));
    }
    @Override
    public SingleResponse<Boolean> updateRolePermissions(String roleId, List<String> permissionIds) {
        // 1.更新角色权限
        boolean result = sysPermissionService.updateRolePermissions(roleId, permissionIds);
        return SingleResponse.of(result);
    }
}
