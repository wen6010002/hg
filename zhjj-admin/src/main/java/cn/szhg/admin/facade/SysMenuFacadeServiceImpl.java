package cn.szhg.admin.facade;

import cn.szhg.admin.domain.entity.SysMenu;
import cn.szhg.admin.domain.entity.convertor.SysMenuConvertor;
import cn.szhg.admin.domain.service.SysMenuService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.exception.AdminErrorCode;
import cn.szhg.api.admin.response.data.MenhuMenuVo;
import cn.szhg.api.admin.response.data.MenuInfo;
import cn.szhg.api.admin.service.SysMenuFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-14 14:45
 */
@DubboService(version = "1.0.0", interfaceClass = SysMenuFacadeService.class)
public class SysMenuFacadeServiceImpl implements SysMenuFacadeService {

    @Autowired
    private SysMenuService sysMenuService;
    @Autowired
    private SysUserService sysUserService;

    @Override
    public SingleResponse<MenuInfo> getMenuById(String id) {
        SysMenu sysMenu = sysMenuService.getById(id);
        if (sysMenu == null) {
            return SingleResponse.fail(AdminErrorCode.MENU_NOT_FOUND);
        }
        return SingleResponse.of(SysMenuConvertor.INSTANCE.mapToVo(sysMenu));
    }

    @Override
    public MultiResponse<MenhuMenuVo> getMenhuMenusByUserId(String userId) {
        // 获取门户导航栏菜单并判断是否能进行访问
        List<MenhuMenuVo> sysMenuVoList = sysMenuService.getMenhuMenu(userId);
        return MultiResponse.of(sysMenuVoList);
    }

    @Override
    public MultiResponse<MenhuMenuVo> getMenhuMenusByUsername(String username) {
        // 1.根据用户名查询用户ID
        String userId = sysUserService.getUserIdByUsername(username);
        if (userId == null) {
            return MultiResponse.of(new ArrayList<>());
        }
        // 获取门户导航栏菜单并判断是否能进行访问
        List<MenhuMenuVo> sysMenuVoList = sysMenuService.getMenhuMenu(userId);
        return MultiResponse.of(sysMenuVoList);
    }


    @Override
    public MultiResponse<MenuInfo> getMenuInfosByUserId(String userId, String type) {
        // 获取用户菜单信息
        List<MenuInfo> menuInfoList = sysMenuService.getMenusByUserId(userId, type);
        return MultiResponse.of(menuInfoList);
    }

    @Override
    public MultiResponse<MenuInfo> getMenuInfosByUsername(String username, String type) {
        String userId = sysUserService.getUserIdByUsername(username);
        if (userId == null) {
            return MultiResponse.of(new ArrayList<>());
        }
        // 获取用户菜单信息
        List<MenuInfo> menuInfoList = sysMenuService.getMenusByUserId(userId, type);
        return MultiResponse.of(menuInfoList);
    }

    @Override
    public MultiResponse<MenuInfo> getMenuByRoleId(String roleId, String type) {
        // 获取角色菜单信息
        List<MenuInfo> menuInfoList = sysMenuService.getMenusByRoleId(roleId, type);
        return MultiResponse.of(menuInfoList);
    }
}
