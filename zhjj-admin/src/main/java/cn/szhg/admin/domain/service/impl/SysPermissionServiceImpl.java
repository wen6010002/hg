package cn.szhg.admin.domain.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.szhg.admin.domain.constant.CacheNameConstant;
import cn.szhg.admin.domain.entity.SysPermission;
import cn.szhg.admin.domain.entity.SysRole;
import cn.szhg.admin.domain.entity.SysRolePermission;
import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.entity.convertor.SysPermissionConvertor;
import cn.szhg.admin.domain.service.SysPermissionService;
import cn.szhg.admin.domain.service.SysRolePermissionService;
import cn.szhg.admin.domain.service.SysRoleService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysPermissionMapper;
import cn.szhg.api.admin.request.PermissionPageQueryRequest;
import cn.szhg.api.admin.response.data.PermissionInfo;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.base.response.PageResponse;
import com.alicp.jetcache.Cache;
import com.alicp.jetcache.CacheManager;
import com.alicp.jetcache.anno.CacheType;
import com.alicp.jetcache.template.QuickConfig;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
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
 * 权限表 服务实现类
 */
@Slf4j
@Service
public class SysPermissionServiceImpl extends ServiceImpl<SysPermissionMapper, SysPermission>
        implements SysPermissionService {

    @Autowired
    private SysUserService sysUserService;
    @Autowired
    private SysRoleService sysRoleService;
    @Autowired
    private SysRolePermissionService sysRolePermissionService;
    @Autowired
    private CacheManager cacheManager;

    private Cache<String, List<PermissionInfo>> roleSysPermissionCache;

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
        List<RoleInfo> roles = sysRoleService.getRolesByUserId(userId);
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
    public List<PermissionInfo> getPermissionsByUsername(String username) {
        log.info("根据用户名获取权限列表, username: {}", username);
        SysUser user = sysUserService.findByUsername(username);
        if (user == null) {
            log.warn("用户不存在, username: {}", username);
            return List.of();
        }
        return getPermissionsByUserId(user.getId());
    }

    @Override
    public PageResponse<PermissionInfo> pageQuery(PermissionPageQueryRequest request) {
        if (request.getCurrentPage() <= 0 || request.getPageSize() <= 0) {
            return PageResponse.empty();
        }

        Page<SysPermission> page = new Page<>(request.getCurrentPage(), request.getPageSize());
        SysPermission query = SysPermissionConvertor.INSTANCE.mapToEntity(request);
        QueryWrapper<SysPermission> queryWrapper = new QueryWrapper<>(query);

        Page<SysPermission> permissionPage = this.baseMapper.selectPage(page, queryWrapper);
        return PageResponse.of(
                SysPermissionConvertor.INSTANCE.mapToVo(permissionPage.getRecords()),
                (int) permissionPage.getTotal(),
                request.getPageSize(),
                request.getCurrentPage()
        );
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
        sysRolePermissionService.remove(new LambdaQueryWrapper<SysRolePermission>()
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
            res = sysRolePermissionService.saveBatch(permissions);
        }
        if (res) {
            // 3.清除缓存
            roleSysPermissionCache.remove(roleId);
        }
        return res;
    }
} 