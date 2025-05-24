package cn.szhg.grantScheludeOld.service.impl;

import cn.szhg.api.notice.service.NoticeFacadeService;
import cn.szhg.grantScheludeOld.domain.constant.DeptRoleConstant;
import cn.szhg.grantScheludeOld.domain.constant.NoticeType;
import cn.szhg.grantScheludeOld.domain.entity.*;
import cn.szhg.grantScheludeOld.infrastructure.mysql.mapper.*;
import cn.szhg.grantScheludeOld.service.UserRoleManageService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
public class UserRoleManageServiceImpl implements UserRoleManageService {

    @Autowired
    private SysUserDeptMapper sysUserDeptMapper;

    @Autowired
    private SysUserRoleMapper sysUserRoleMapper;

    @Autowired
    private SysProfileUserRoleMapper sysProfileUserRoleMapper;
    @Autowired
    private SysAnalysisUserRoleMapper sysAnalysisUserRoleMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private SysRoleMapper sysRoleMapper;
    @Autowired
    private SysDeptMapper sysDeptMapper;
    @Autowired
    private NoticeFacadeService noticeFacadeService;


    @Override
    public List<String> getUserIdsByDeptIds(List<String> deptIds) {
        if (deptIds == null || deptIds.isEmpty()) {
            return new ArrayList<>();
        }
        LambdaQueryWrapper<SysUserDept> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(SysUserDept::getUserId);
        wrapper.in(SysUserDept::getDeptId, deptIds);
        return sysUserDeptMapper.selectList(wrapper).stream().map(SysUserDept::getUserId).toList();
    }

    @Override
    public List<SysUserDept> getUserDeptsByDeptIds(List<String> deptIds) {
        if (deptIds == null || deptIds.isEmpty()) {
            return new ArrayList<>();
        }
        LambdaQueryWrapper<SysUserDept> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(SysUserDept::getDeptId, deptIds);
        return sysUserDeptMapper.selectList(wrapper);
    }

    @Override
    public List<String> getUserIdsByRoleIds(List<String> roleIds) {
        if (roleIds == null || roleIds.isEmpty()) {
            return new ArrayList<>();
        }
        LambdaQueryWrapper<SysUserRole> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(SysUserRole::getUserId);
        wrapper.in(SysUserRole::getRoleId, roleIds);
        return sysUserRoleMapper.selectList(wrapper).stream()
                .map(SysUserRole::getUserId)
                .distinct()
                .collect(Collectors.toList());
    }


    @Override
    public List<String> getPaiZhuJiJianZuUserIds() {
        List<String> deptIds = sysDeptMapper.getPaiZhuJiJianZuDeptIds();
        return getUserIdsByDeptIds(deptIds);
    }

    @Override
    public List<String> getUserIdsFromDeptAt3rdDepthByDeptNames(List<String> deptNames) {
        if (CollectionUtils.isEmpty(deptNames)) {
            return new ArrayList<>();
        }
        //二级部门id
        LambdaQueryWrapper<SysDept> deptWrapper = new LambdaQueryWrapper<>();
        deptWrapper.select(SysDept::getId);
        deptWrapper.eq(SysDept::getParentId, DeptRoleConstant.SHENZHEN_HAIGUAN_DEPT_ID);
        List<String> deptIdsAt2rdDepth = sysDeptMapper.selectList(deptWrapper).stream()
                .map(SysDept::getId)
                .distinct()
                .toList();
        //三级部门id
        LambdaQueryWrapper<SysDept> deptWrapperAt3rdDepth = new LambdaQueryWrapper<>();
        deptWrapperAt3rdDepth.select(SysDept::getId);
        deptWrapperAt3rdDepth.in(SysDept::getParentId, deptIdsAt2rdDepth);
        deptWrapperAt3rdDepth.in(SysDept::getName, deptNames);
        List<String> deptIdsAt3rdDepth = sysDeptMapper.selectList(deptWrapperAt3rdDepth).stream()
                .map(SysDept::getId)
                .distinct()
                .toList();
        //三级部门下所有用户id
        return getUserIdsByDeptIds(deptIdsAt3rdDepth);
    }

    @Override
    public List<String> getUserIdsFromDeptAt3rdDepthByDeptNamesAndParentDeptName(Map<String, List<String>> deptNames) {
        List<String> deptNamesAt2rdDepth = deptNames.keySet().stream()
                .distinct()
                .toList();
        if (CollectionUtils.isEmpty(deptNamesAt2rdDepth)) {
            return List.of();
        }
        //二级部门id
        LambdaQueryWrapper<SysDept> deptWrapper = new LambdaQueryWrapper<>();
        deptWrapper.select(SysDept::getId, SysDept::getName);
        deptWrapper.eq(SysDept::getParentId, DeptRoleConstant.SHENZHEN_HAIGUAN_DEPT_ID);
        deptWrapper.in(SysDept::getName, deptNamesAt2rdDepth);
        List<SysDept> deptsAt2rdDepth = sysDeptMapper.selectList(deptWrapper);
        //三级部门id
        List<String> deptIds = new ArrayList<>();
        for (SysDept parentDept : deptsAt2rdDepth) {
            if( StringUtils.isBlank(parentDept.getId()) || StringUtils.isBlank(parentDept.getName())) {
                continue;
            }
            List<String> deptNamesAt3rdDepth = deptNames.get(parentDept.getName());
            if (CollectionUtils.isEmpty(deptNamesAt3rdDepth)) {
                continue;
            }
            LambdaQueryWrapper<SysDept> deptWrapperAt3rdDepth = new LambdaQueryWrapper<>();
            deptWrapperAt3rdDepth.select(SysDept::getId);
            deptWrapperAt3rdDepth.eq(SysDept::getParentId, parentDept.getId());
            deptWrapperAt3rdDepth.in(SysDept::getName, deptNamesAt3rdDepth);
            List<String> deptIdsAt3rdDepth = sysDeptMapper.selectList(deptWrapperAt3rdDepth).stream()
                    .map(SysDept::getId)
                    .distinct()
                    .toList();
            deptIds.addAll(deptIdsAt3rdDepth);
        }
        //三级部门下所有用户id
        return getUserIdsByDeptIds(deptIds);
    }

    @Override
    public void grantRolesToUsers(List<String> userIds, List<String> roleIds) {
        if (CollectionUtils.isEmpty(userIds) || CollectionUtils.isEmpty(roleIds)) {
            log.warn("用户id或角色id为空");
            return;
        }
        userIds = userIds.stream().distinct().collect(Collectors.toList());
        roleIds = roleIds.stream().distinct().collect(Collectors.toList());

        log.info("为角色id{}，授予角色数量{}", roleIds, userIds.size());
        // 批量插入用户-角色关系
        for (String userId : userIds) {
            for (String roleId : roleIds) {
                SysUserRole userRole = new SysUserRole();
                userRole.setUserId(userId);
                userRole.setRoleId(roleId);
                sysUserRoleMapper.insert(userRole);
            }
        }
    }

    @Override
    public void removeRolesFromUsers(List<String> userIds, List<String> roleIds) {
        if (CollectionUtils.isEmpty(userIds) || CollectionUtils.isEmpty(roleIds)) {
            return;
        }
        // 批量删除用户-角色关系
        LambdaQueryWrapper<SysUserRole> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(SysUserRole::getUserId, userIds)
                .in(SysUserRole::getRoleId, roleIds);
        sysUserRoleMapper.delete(wrapper);
    }

    @Override
    public void grantRolesToUsersByUserDepts(List<SysUserDept> sysUserDepts, List<String> roleIds) {
        if (CollectionUtils.isEmpty(sysUserDepts) || CollectionUtils.isEmpty(roleIds)) {
            return;
        }
        // 获取用户id
        List<String> userIds = sysUserDepts.stream()
                .map(SysUserDept::getUserId)
                .distinct()
                .collect(Collectors.toList());
        // 批量插入用户-角色关系
        grantRolesToUsers(userIds, roleIds);
    }


    @Override
    public void grantRolesToUsersByDeptIds(List<String> deptIds, List<String> roleIds) {
        List<SysUserDept> userDepts = getUserDeptsByDeptIds(deptIds);
        if (CollectionUtils.isEmpty(userDepts) || CollectionUtils.isEmpty(roleIds)) {
            return;
        }
        grantRolesToUsersByUserDepts(userDepts, roleIds);
    }

    @Override
    public void grantProfileRolesToUsersByUserIds(List<String> userIds, List<String> roleIds) {
        userIds = userIds.stream().distinct().collect(Collectors.toList());
        roleIds = roleIds.stream().distinct().collect(Collectors.toList());
        log.info("为角色id{}，授予角色数量{}", roleIds, userIds.size());
        // 批量插入用户-角色关系
        for (String userId : userIds) {
            for (String roleId : roleIds) {
                SysProfileUserRole userRole = new SysProfileUserRole();
                userRole.setUserId(userId);
                userRole.setRoleId(roleId);
                sysProfileUserRoleMapper.insert(userRole);
            }
        }
    }

    @Override
    public void grantProfileRolesToUsersByDeptIds(List<String> deptIds, List<String> roleIds) {

        List<String> userIds = getUserIdsByDeptIds(deptIds);
        if (CollectionUtils.isEmpty(userIds) || CollectionUtils.isEmpty(roleIds)) {
            return;
        }
        grantProfileRolesToUsersByUserIds(userIds, roleIds);
    }

    @Override
    public void grantAnalysisRolesToUsersByUserIds(List<String> userIds, List<String> roleIds) {
        userIds = userIds.stream().distinct().collect(Collectors.toList());
        roleIds = roleIds.stream().distinct().collect(Collectors.toList());
        log.info("为角色id{}，授予角色数量{}", roleIds, userIds.size());
        // 批量插入用户-角色关系
        for (String userId : userIds) {
            for (String roleId : roleIds) {
                SysAnalysisUserRole userRole = new SysAnalysisUserRole();
                userRole.setUserId(userId);
                userRole.setRoleId(roleId);
                sysAnalysisUserRoleMapper.insert(userRole);
            }
        }
    }

    @Override
    public void grantAnalysisRolesToUsersByDeptIds(List<String> deptIds, List<String> roleIds) {
        List<String> userIds = getUserIdsByDeptIds(deptIds);
        if (CollectionUtils.isEmpty(userIds) || CollectionUtils.isEmpty(roleIds)) {
            return;
        }
        // 批量插入用户-角色关系
        grantAnalysisRolesToUsersByUserIds(userIds, roleIds);
    }

    /**
     * 通知用户
     */
//    @Override
//    public void noticeUsers(List<String> userIds, NoticeType type) {
////        // 根据用户id获取用户消息
//        List<SysUser> users = getUserByUserIds(userIds);
//        if (CollectionUtils.isEmpty(users)) {
//            return;
//        }
//        switch (type) {
//            case DELETE_ROLE -> {
//                for (SysUser user : users) {
//                    Thread.ofVirtual().start(() -> {
//                        // 发送移除角色通知
//                        String message = String.format("【%s】%s  被移除 党廉授权",
//                                Optional.of(user.getUsername()).orElse(""),
//                                Optional.of(user.getRealname()).orElse(""));
//                        log.info(message);
//                        noticeFacadeService.sendMsg(user.getUserSantongyiId(), user.getUsername(), message);
//                    });
//                }
//            }
//            default -> {
//                log.warn("未知通知类型: {}", type);
//            }
//        }
//    }

    private List<SysUser> getUserByUserIds(List<String> userIds) {
        if (CollectionUtils.isEmpty(userIds)) {
            return new ArrayList<>();
        }
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(SysUser::getId, userIds);
        return sysUserMapper.selectList(wrapper);
    }


    @Override
    public List<String> getUserIdsByUsernames(List<String> usernames) {
        if (CollectionUtils.isEmpty(usernames)) {
            return new ArrayList<>();
        }
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(SysUser::getId);
        wrapper.in(SysUser::getUsername, usernames);
        List<SysUser> users = sysUserMapper.selectList(wrapper);
        return users.stream()
                .map(SysUser::getId)
                .distinct()
                .collect(Collectors.toList());
    }

}