package cn.szhg.admin.controller.userManagement;

import cn.szhg.admin.domain.constant.MenuTypeEnum;
import cn.szhg.admin.domain.entity.SysMenu;
import cn.szhg.admin.domain.entity.request.MenuCreateRequest;
import cn.szhg.admin.domain.entity.request.MenuUpdateRequest;
import cn.szhg.admin.domain.service.SysMenuService;
import cn.szhg.admin.domain.entity.request.MenuPageQueryRequest;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/system/menu")
public class MenuManagementController {
    private final SysMenuService sysMenuService;

    /**
     * 分页查询菜单列表
     * @param request 分页查询请求参数
     * @return 菜单分页数据
     */
    @GetMapping("/page")
    public Result<?> getPage(MenuPageQueryRequest request) {
        return Result.success(sysMenuService.pageQuery(request));
    }

    /**
     * 根据ID查询菜单详细信息
     * @param id 菜单ID
     * @return 菜单详细信息
     */
    @GetMapping("/{id}")
    public Result<SysMenu> getMenuById(@PathVariable String id) {
        SysMenu menu = sysMenuService.getById(id);
        if (menu == null) {
            return Result.error("MENU_NOT_FOUND", "菜单不存在");
        }
        return Result.success(menu);
    }

    /**
     * 获取所有菜单类型
     * @return 菜单类型列表
     */
    @GetMapping("/types")
    public Result<List<Map<String, String>>> getMenuTypes() {
        List<Map<String, String>> menuTypes = Arrays.stream(MenuTypeEnum.values())
                .map(type -> {
                    Map<String, String> map = new HashMap<>();
                    map.put("value", type.getValue());
                    map.put("label", type.getLabel());
                    return map;
                })
                .collect(Collectors.toList());
        return Result.success(menuTypes);
    }

    /**
     * 创建父级菜单
     * @param request 菜单创建请求参数（parentId为空）
     * @return 创建成功的菜单ID
     */
    @PostMapping("/parent")
    public Result<String> createParentMenu(@RequestBody MenuCreateRequest request) {
        // 确保parentId为空，这是创建顶级菜单
        request.setParentId(null);
        String menuId = sysMenuService.createMenu(request);
        return Result.success(menuId);
    }

    /**
     * 创建子菜单
     * @param request 菜单创建请求参数（parentId必填）
     * @return 创建成功的菜单ID
     */
    @PostMapping("/child")
    public Result<String> createChildMenu(@RequestBody MenuCreateRequest request) {
        if (request.getParentId() == null || request.getParentId().trim().isEmpty()) {
            return Result.error("INVALID_PARAM", "创建子菜单时，父级菜单ID不能为空");
        }
        String menuId = sysMenuService.createMenu(request);
        return Result.success(menuId);
    }

    /**
     * 更新菜单
     * @param request 菜单更新请求参数
     * @return 更新是否成功
     */
    @PutMapping
    public Result<Boolean> updateMenu(@RequestBody MenuUpdateRequest request) {
        if (request.getId() == null || request.getId().trim().isEmpty()) {
            return Result.error("INVALID_PARAM", "菜单ID不能为空");
        }
        boolean success = sysMenuService.updateMenu(request);
        return Result.success(success);
    }

    /**
     * 删除菜单（级联删除所有子菜单）
     * @param id 菜单ID
     * @return 删除是否成功
     */
    @DeleteMapping("/{id}")
    public Result<Boolean> deleteMenu(@PathVariable String id) {
        boolean success = sysMenuService.deleteMenuWithChildren(id);
        return Result.success(success);
    }
}
