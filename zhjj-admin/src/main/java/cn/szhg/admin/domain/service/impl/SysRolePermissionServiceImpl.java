package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.constant.CacheNameConstant;
import cn.szhg.admin.domain.entity.SysRole;
import cn.szhg.admin.domain.entity.SysRolePermission;
import cn.szhg.admin.domain.entity.convertor.SysPermissionConvertor;
import cn.szhg.admin.domain.service.SysRolePermissionService;
import cn.szhg.admin.domain.service.SysRoleService;
import cn.szhg.admin.domain.service.SysUserRoleService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysRolePermissionMapper;
import cn.szhg.api.admin.response.data.PermissionInfo;
import cn.szhg.api.admin.response.data.RoleInfo;
import com.alicp.jetcache.Cache;
import com.alicp.jetcache.CacheManager;
import com.alicp.jetcache.anno.CacheType;
import com.alicp.jetcache.template.QuickConfig;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * 角色权限关联表 服务实现类
 */
@Service
@Slf4j
public class SysRolePermissionServiceImpl extends ServiceImpl<SysRolePermissionMapper, SysRolePermission> implements SysRolePermissionService {
    @Autowired
    private CacheManager cacheManager;

    private Cache<String, List<PermissionInfo>> roleSysPermissionCache;

    @Autowired
    private SysRoleService sysRoleService;
    @Autowired
    private SysUserRoleService sysUserRoleService;
    @PostConstruct
    public void init() {
        QuickConfig idQc = QuickConfig.newBuilder(CacheNameConstant.ROLE_PERMISSION_INFO_CACHE)
                .cacheType(CacheType.BOTH)
                .syncLocal(true)
                .expire(Duration.ofSeconds(CacheNameConstant.ROLE_PERMISSION_INFO_CACHE_EXPIRE))
                .build();
        roleSysPermissionCache = cacheManager.getOrCreateCache(idQc);
    }
    @Override
    public List<PermissionInfo> getPermissionsByRoleId(String roleId) {
        List<PermissionInfo> permissions = roleSysPermissionCache.get(roleId);
        if (permissions != null) {
            return permissions;
        }
        permissions = SysPermissionConvertor.INSTANCE.mapToVo(this.baseMapper.getPermissionIdsByRoleId(roleId));
        roleSysPermissionCache.put(roleId, permissions);
        return permissions;
    }

    @Override
    public List<PermissionInfo> getPermissionsByUserId(String userId) {
        log.info("根据用户ID获取权限列表, userId: {}", userId);
        List<RoleInfo> roles = sysUserRoleService.getRolesByUserId(userId);
        if (roles == null || roles.isEmpty()) {
            return new ArrayList<>();
        }
        List<String> roleIds = roles.stream()
                .map(RoleInfo::getId)
                .toList();
        List<PermissionInfo> results = new ArrayList<>();
        for (String roleId : roleIds) {
            List<PermissionInfo> permissions = this.getPermissionsByRoleId(roleId);
            if (permissions != null) {
                results.addAll(permissions);
            }
        }
        return results;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateRolePermissions(String roleId, List<String> permissionIds) {
        // 1.根据角色ID查询角色信息
        SysRole sysRole = sysRoleService.getById(roleId);
        if (sysRole == null) {
            log.warn("角色不存在, roleId: {}", roleId);
            return false;
        }
        // 2.删除角色原有权限
        this.remove(new LambdaQueryWrapper<SysRolePermission>()
                .eq(SysRolePermission::getRoleId, roleId));
        // 3.添加新权限
        boolean res = false;
        if (permissionIds != null && !permissionIds.isEmpty()) {
            List<SysRolePermission> permissions = permissionIds.stream()
                    .map(permissionId -> {
                        SysRolePermission sysRolePermission = new SysRolePermission();
                        sysRolePermission.setRoleId(roleId);
                        sysRolePermission.setPermissionId(permissionId);
                        return sysRolePermission;
                    })
                    .toList();
            res = this.saveBatch(permissions);
        }
        if (res) {
            // 3.清除缓存
            roleSysPermissionCache.remove(roleId);
        }
        return res;
    }
}
