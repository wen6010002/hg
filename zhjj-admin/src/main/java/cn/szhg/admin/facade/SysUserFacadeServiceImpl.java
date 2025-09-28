package cn.szhg.admin.facade;

import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.entity.convertor.SysUserConvertor;
import cn.szhg.admin.domain.service.SysRolePermissionService;
import cn.szhg.admin.domain.service.SysUserRoleService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.exception.AdminErrorCode;
import cn.szhg.api.admin.request.LianzhengRequest;
import cn.szhg.api.admin.request.UserPageQueryRequest;
import cn.szhg.api.admin.response.data.*;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-14 15:05
 */
@DubboService(version = "1.0.0")
@RequiredArgsConstructor
public class SysUserFacadeServiceImpl implements SysUserFacadeService {

    private final SysUserService sysUserService;

    private final SysRolePermissionService sysRolePermissionService;

    private final SysUserRoleService sysUserRoleService;

    @Override
    public SingleResponse<UserInfo> getUserInfoByUserId(String userId) {
        // 1.根据userId查询用户信息
        SysUser sysUser = sysUserService.getById(userId);
        // 2.判断用户是否存在
        if (sysUser == null) {
            return SingleResponse.fail(AdminErrorCode.USER_NOT_EXIST);
        }
        return SingleResponse.of(convertor(sysUser));
    }

    @Override
    public MultiResponse<UserInfo> getUserInfoByUserIds(List<String> userIds) {
        if (userIds == null || userIds.isEmpty()) {
            return MultiResponse.of(new ArrayList<>());
        }
        List<SysUser> sysUsers = sysUserService.listByIds(userIds);
        // 2.判断用户是否存在
        List<UserInfo> userInfos = sysUsers.stream()
                .map(this::convertor)
                .collect(Collectors.toCollection(ArrayList::new));
        return MultiResponse.of(userInfos);
    }

    @Override
    public SingleResponse<UserInfo> getUserInfoByUsername(String username) {
        // 1.根据用户名查询用户信息
        SysUser sysUser = sysUserService.findByUsername(username);
        // 2.判断用户是否存在
        if (sysUser == null) {
            return SingleResponse.fail(AdminErrorCode.USER_NOT_EXIST);
        }
        return SingleResponse.of(convertor(sysUser));
    }

    @Override
    public SingleResponse<UserInfo> getUserInfoByUserNameAndPassword(String username, String password) {
        // 1.根据用户名和密码查询用户信息
        SysUser sysUser = sysUserService.findByUsername(username);
        // 2.判断用户是否存在
        if (sysUser == null) {
            return SingleResponse.fail(AdminErrorCode.USER_NOT_EXIST);
        }
        // 3.判断密码是否正确
        if (!sysUser.getPassword().equals(password)) {
            return SingleResponse.fail(AdminErrorCode.USER_PASSWORD_ERROR);
        }
        return SingleResponse.of(convertor(sysUser));
    }

    @Override
    public List<Map<String, String>> getUserInfo(UserModelCustomInfo userModelCustomInfo) {
        String customCode=userModelCustomInfo.getCustomsCode();
        System.out.println(customCode);
        String modelCode=userModelCustomInfo.getModelId();
        System.out.println(modelCode);
        return sysUserService.getUserInfo(customCode,modelCode);
    }

    @Override
    public SingleResponse<UserInfo> getUserInfoByUsernameOrRealName(String keyWord) {
        return SingleResponse.of(convertor(sysUserService.getUserInfoByUsernameOrRealName(keyWord)));
    }

    @Override
    public SingleResponse<Long> getCoveredPeopleNumber() {
        return SingleResponse.of(sysUserService.getCoveredPeopleNumber());
    }

    @Override
    public MultiResponse<UserInfo> selectUserInfo() {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(SysUser::getId, SysUser::getUsername, SysUser::getRealname)
                .isNotNull(SysUser::getUsername)
                .isNotNull(SysUser::getRealname)
                .ne(SysUser::getUsername,"")
                .ne(SysUser::getRealname,"")
        ;
        List<SysUser> sysUsers = sysUserService.list(wrapper);
        return MultiResponse.of(sysUsers.stream().map(SysUserConvertor.INSTANCE::mapToVo).toList());
    }

    @Override
    public PageResponse<UserInfo> pageQuery(UserPageQueryRequest request) {
        // 1. 根据
        PageResponse<SysUser> pageResponse = sysUserService.pageQuery(request);
        // 2. 判断用户是否存在
        PageResponse<UserInfo> response = new PageResponse<>();
        if (!pageResponse.getSuccess()) {
            response.setSuccess(false);
            return response;
        }
        response.setSuccess(true);
        List<UserInfo> userInfos = pageResponse.getDatas().stream()
                .map(this::convertor)
                .toList();
        response.setDatas(userInfos);
        response.setCurrentPage(pageResponse.getCurrentPage());
        response.setPageSize(pageResponse.getPageSize());
        response.setTotal(pageResponse.getTotal());
        response.setTotalPage(pageResponse.getTotalPage());
        return response;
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

    @Override
    public PageResponse<SysUserSynVO> selectMyPage(LianzhengRequest request) {
        return sysUserService.selectMyPage(request);
    }

    @Override
    public SingleResponse<UserNumInDeptVO> getCountByDept(String deptId) {
        return SingleResponse.of(sysUserService.getCountByDept(deptId));
    }
}
