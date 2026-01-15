package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysMenu;
import cn.szhg.admin.domain.entity.request.MenuPageQueryRequest;
import cn.szhg.admin.domain.entity.request.MenuRequest;
import cn.szhg.api.admin.response.data.MenhuMenuVo;
import cn.szhg.api.admin.response.data.MenuInfo;
import cn.szhg.base.response.PageResponse;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

/**
* @author 30597
* @description 针对表【sys_dept】的数据库操作Service
* @createDate 2025-04-14 10:40:50
*/
public interface SysMenuService extends IService<SysMenu> {

    /**
     * 根据用户ID查询对应的菜单列表
     * @param userId 用户ID
     * @return 菜单列表
     */
    List<MenhuMenuVo> getMenhuMenu(String userId);

    /**
     * 根据用户ID查询对应的菜单ID列表
     * @param userId 用户ID
     * @return 菜单ID列表
     */
    List<String> getMenuIdsByUserId(String userId,String type);

    /**
     * 根据用户ID查询对应的所有菜单
     * @param userId 用户ID
     * @return 菜单列表
     */
    List<MenuInfo> getMenusByUserId(String userId, String type);
    /**
     * 根据角色ID查询对应的所有菜单
     * @param roleId 角色id
     * @return 菜单列表
     */
    List<MenuInfo> getMenusByRoleId(String roleId, String type);

    /**
     * 根据类型查询权限ID
     * @param type 模块类型
     * @return 权限ID列表
     */
    List<String> getPermissionsIdByType(String type);

    PageResponse<SysMenu> pageQuery(MenuPageQueryRequest request);

    /**
     * 创建菜单
     * @param request 菜单请求（id为空时为创建）
     * @return 创建的菜单ID
     */
    String createMenu(MenuRequest request);

    /**
     * 更新菜单
     * @param request 菜单请求（id不为空时为更新）
     * @return 是否更新成功
     */
    boolean updateMenu(MenuRequest request);

    /**
     * 删除菜单及其所有子菜单
     * @param menuId 菜单ID
     * @return 是否删除成功
     */
    boolean deleteMenuWithChildren(String menuId);

    /**
     * 上传菜单图标并更新菜单的menu_icon字段
     * @param menuId 菜单ID
     * @param file 图标文件
     * @return 上传结果，包含fileId、fileName、bucketName、iconUrl
     */
    Map<String, Object> uploadMenuIcon(Long menuId, MultipartFile file);
}
