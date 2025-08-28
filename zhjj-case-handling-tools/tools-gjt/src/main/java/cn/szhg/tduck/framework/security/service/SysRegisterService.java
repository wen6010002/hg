package cn.szhg.tduck.framework.security.service;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;

import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.system.constant.SysConfigConstants;
import cn.szhg.tduck.system.constant.SystemConstants;
import cn.szhg.tduck.system.constant.UserConstants;
import cn.szhg.tduck.system.entity.SysUserEntity;
import cn.szhg.tduck.system.request.RegisterRequest;
import cn.szhg.tduck.system.service.SysConfigService;
import cn.szhg.tduck.system.service.SysUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import static cn.szhg.tduck.system.constant.SysConfigConstants.REGISTER_ROLE;


/**
 * 注册
 *
 * @author tduck
 */
@Component
@RequiredArgsConstructor
public class SysRegisterService {
    private final SysUserService userService;

    private final SysConfigService configService;

    /**
     * 注册
     */
    public Result<String> register(RegisterRequest request) {
        if (!SystemConstants.YES_STATUS.equalsIgnoreCase(configService.getConfigValueByKey(SysConfigConstants.REGISTER_ENABLE))) {
            return Result.failed("暂未开启注册功能，请联系管理员！");
        }
        if (UserConstants.NOT_UNIQUE.equals(userService.checkUsernameUnique(request.getUsername()))) {
            return Result.failed("保存账号'" + request.getUsername() + "'失败，注册账号已存在");
        }
        SysUserEntity sysUser = new SysUserEntity();
        sysUser.setUsername(request.getUsername());
        if (StrUtil.isBlank(request.getRealname())) {
            request.setRealname(request.getUsername());
        }
        sysUser.setRealname(request.getRealname());
        sysUser.setEmail(request.getEmail());
        sysUser.setPhone(request.getPhone());
        sysUser.setSex(request.getSex());
        //默认注册用户角色
        String roleId = configService.getConfigValueByKey(REGISTER_ROLE);
        if (StrUtil.isNotEmpty(roleId) && NumberUtil.isNumber(roleId)) {
            sysUser.setRoleIds(CollUtil.newArrayList(roleId));
        }
        //默认注册部门
        String deptId = configService.getConfigValueByKey(SysConfigConstants.REGISTER_DEPT);
        if (StrUtil.isNotEmpty(deptId) && NumberUtil.isNumber(deptId)) {
            sysUser.setDeptId(deptId);
        }
        // 默认密码
        String defaultPassword = configService.getConfigValueByKey(SysConfigConstants.DEFAULT_PASSWORD);
        if (StrUtil.isEmpty(request.getPassword())) {
            sysUser.setPassword(SecurityUtils.encryptPassword(StrUtil.emptyToDefault(defaultPassword, "123456")));
        } else {
            sysUser.setPassword(SecurityUtils.encryptPassword(request.getPassword()));
        }
        String userId = userService.insertUser(sysUser);
        if (ObjectUtil.isNull(userId)) {
            return Result.failed("注册失败,请联系系统管理员！");
        }
        return Result.success(userId);
    }

}
