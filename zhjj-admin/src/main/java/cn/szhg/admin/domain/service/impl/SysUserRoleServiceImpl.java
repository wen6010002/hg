package cn.szhg.admin.domain.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.szhg.admin.domain.constant.CacheNameConstant;
import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.entity.SysUserRole;
import cn.szhg.admin.domain.entity.convertor.SysRoleConvertor;
import cn.szhg.admin.domain.service.SysUserRoleService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysUserRoleMapper;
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
import java.util.List;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-22 15:27
 */
@Service
@Slf4j
public class SysUserRoleServiceImpl extends ServiceImpl<SysUserRoleMapper, SysUserRole>
        implements SysUserRoleService {
    @Autowired
    private CacheManager cacheManager;

    private Cache<String, List<RoleInfo>> userRolesCache;
    @Autowired
    private SysUserService sysUserService;
    @PostConstruct
    public void init() {
        QuickConfig idQc = QuickConfig.newBuilder(CacheNameConstant.USER_ROLE_INFO_CACHE)
                .cacheType(CacheType.BOTH)
                .syncLocal(true)
                .expire(Duration.ofSeconds(CacheNameConstant.USER_ROLE_INFO_CACHE_EXPIRE))
                .build();
        userRolesCache = cacheManager.getOrCreateCache(idQc);
    }

    @Override
    public List<RoleInfo> getRolesByUserId(String userId) {
        List<RoleInfo> cachedRoles = userRolesCache.get(userId);
        if (cachedRoles != null) {
            return cachedRoles;
        }
        cachedRoles = SysRoleConvertor.INSTANCE.mapToVo(this.baseMapper.getRolesByUserId(userId));
        userRolesCache.put(userId, cachedRoles);
        return cachedRoles;
    }

    @Override
    public List<String> getRolesIdsByUserId(String userId) {
        return this.baseMapper.getRoleIdsByUserId(userId);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateUserRoles(String userId, List<String> roleIds) {
        // 1.根据用户ID查询用户信息
        SysUser sysUser = sysUserService.getById(userId);
        if (sysUser == null) {
            log.warn("用户不存在, userId: {}", userId);
            return false;
        }

        // 2.更新用户角色
        // 2.1 删除用户原有角色
        this.remove(new LambdaQueryWrapper<SysUserRole>()
                .eq(SysUserRole::getUserId, userId));
        // 2.2 添加新角色
        boolean res = false;
        if (roleIds != null && !roleIds.isEmpty()) {
            List<SysUserRole> roles = roleIds.stream()
                    .map(roleId -> {
                        SysUserRole userRole = new SysUserRole();
                        userRole.setUserId(userId);
                        userRole.setRoleId(roleId);
                        return userRole;
                    }).toList();
            res = this.saveBatch(roles);
        }
        if (res) {
            // 3.清除缓存
            userRolesCache.remove(userId);
            StpUtil.logout(userId);
        }
        return res;
    }
}
