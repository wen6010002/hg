package cn.szhg.admin.domain.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.admin.domain.entity.SysPermission;
import cn.szhg.admin.domain.entity.SysPermissionMenu;
import cn.szhg.admin.domain.service.SysPermissionMenuService;
import cn.szhg.admin.domain.service.SysPermissionService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysPermissionMenuMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 权限菜单关联表 服务实现类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SysPermissionMenuServiceImpl extends ServiceImpl<SysPermissionMenuMapper, SysPermissionMenu>
        implements SysPermissionMenuService {

    private final SysPermissionService sysPermissionService;

    @Override
    public List<String> getPermitsByMenuId(String menuId) {
        return this.baseMapper.getPermitsByMenuId(menuId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateMenuPermissions(String menuId, List<String> permits) {
        // 1. 删除菜单原有的权限关联
        this.remove(new LambdaQueryWrapper<SysPermissionMenu>()
                .eq(SysPermissionMenu::getMenuId, menuId));

        // 2. 如果权限标识列表为空，直接返回成功
        if (CollUtil.isEmpty(permits)) {
            return true;
        }

        // 3. 根据权限标识查询权限ID
        LambdaQueryWrapper<SysPermission> permissionWrapper = new LambdaQueryWrapper<>();
        permissionWrapper.in(SysPermission::getPermit, permits);
        List<SysPermission> permissions = sysPermissionService.list(permissionWrapper);

        if (CollUtil.isEmpty(permissions)) {
            log.warn("未找到对应的权限记录, permits: {}", permits);
            return true;
        }

        // 4. 创建权限菜单关联记录
        List<SysPermissionMenu> permissionMenus = permissions.stream()
                .map(permission -> {
                    SysPermissionMenu permissionMenu = new SysPermissionMenu();
                    permissionMenu.setMenuId(menuId);
                    permissionMenu.setPermissionId(permission.getId());
                    return permissionMenu;
                })
                .collect(Collectors.toList());

        // 5. 批量保存
        return this.saveBatch(permissionMenus);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByMenuId(String menuId) {
        return this.remove(new LambdaQueryWrapper<SysPermissionMenu>()
                .eq(SysPermissionMenu::getMenuId, menuId));
    }
}
