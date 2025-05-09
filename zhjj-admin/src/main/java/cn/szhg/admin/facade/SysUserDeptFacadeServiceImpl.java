package cn.szhg.admin.facade;

import cn.szhg.admin.domain.entity.SysDept;
import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.entity.SysUserDept;
import cn.szhg.admin.domain.entity.convertor.SysDeptConvertor;
import cn.szhg.admin.domain.entity.convertor.SysUserConvertor;
import cn.szhg.admin.domain.entity.convertor.SysUserDeptConvertor;
import cn.szhg.admin.domain.service.*;
import cn.szhg.api.admin.response.data.*;
import cn.szhg.api.admin.service.SysUserDeptFacadeService;
import cn.szhg.base.response.MultiResponse;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户-部门表(SysUserDept)表服务实现类
 *
 * @author 30597
 * @since 2025-04-14 15:03
 */
@DubboService(version = "1.0.0")
public class SysUserDeptFacadeServiceImpl implements SysUserDeptFacadeService {

    @Autowired
    private SysUserDeptService userDeptService;
    @Autowired
    private SysRolePermissionService sysRolePermissionService;
    @Autowired
    private SysUserRoleService sysUserRoleService;

    @Override
    public MultiResponse<DeptInfo> getDeptsByUserId(String userId) {
        List<SysDept> sysDepts = userDeptService.getDeptsByUserId(userId);
        if (sysDepts == null || sysDepts.isEmpty()) {
            return MultiResponse.of(new ArrayList<>());
        }
        return MultiResponse.of(SysDeptConvertor.INSTANCE.mapToVo(sysDepts));
    }

    @Override
    public MultiResponse<UserInfo> getUsersByDeptId(String deptId) {
        List<SysUser> sysUsers = userDeptService.getUsersByDeptId(deptId);
        if (sysUsers == null || sysUsers.isEmpty()) {
            return MultiResponse.of(new ArrayList<>());
        }
        List<UserInfo> userInfos = sysUsers.stream().map(this::convertor).toList();
        return MultiResponse.of(userInfos);
    }


    @Override
    public MultiResponse<UserDeptInfo> getUserDeptsByDeptIds(List<String> deptIds) {
        if (deptIds == null || deptIds.isEmpty()) {
            return MultiResponse.of(new ArrayList<>());
        }
        List<SysUserDept> sysUserDepts = userDeptService.getUserDeptsByDeptIds(deptIds);
        return MultiResponse.of(SysUserDeptConvertor.INSTANCE.mapToVo(sysUserDepts));
    }


    public UserInfo convertor(SysUser sysUser) {
        if (sysUser == null) {
            return null;
        }
        UserInfo userInfo = SysUserConvertor.INSTANCE.mapToVo(sysUser);
        List<PermissionInfo> permissions = sysRolePermissionService.getPermissionsByUserId(sysUser.getId());
        if (permissions != null && !permissions.isEmpty()) {
            userInfo.setPermissionList(permissions.stream().map(PermissionInfo::getName).filter(StringUtils::isNotBlank).collect(Collectors.joining(",")));
        }
        List<RoleInfo> roles = sysUserRoleService.getRolesByUserId(sysUser.getId());
        if (roles != null && !roles.isEmpty()) {
            userInfo.setRoleList(roles.stream().map(RoleInfo::getName).filter(StringUtils::isNotBlank).collect(Collectors.joining(",")));
        }
        return userInfo;
    }

}
