package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysPermissionMenu;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 权限菜单关联表 服务接口
 */
public interface SysPermissionMenuService extends IService<SysPermissionMenu> {

    /**
     * 根据菜单ID获取权限标识列表
     *
     * @param menuId 菜单ID
     * @return 权限标识列表
     */
    List<String> getPermitsByMenuId(String menuId);

    /**
     * 更新菜单的权限关联
     *
     * @param menuId 菜单ID
     * @param permits 权限标识列表（如 ["system:user:da", "system:user:oa"]）
     * @return 是否成功
     */
    boolean updateMenuPermissions(String menuId, List<String> permits);

    /**
     * 删除菜单的所有权限关联
     *
     * @param menuId 菜单ID
     * @return 是否成功
     */
    boolean deleteByMenuId(String menuId);
}
