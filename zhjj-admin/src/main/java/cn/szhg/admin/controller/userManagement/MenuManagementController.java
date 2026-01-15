package cn.szhg.admin.controller.userManagement;

import cn.szhg.admin.domain.constant.MenuTypeEnum;
import cn.szhg.admin.domain.entity.SysMenu;
import cn.szhg.admin.domain.entity.request.MenuPageQueryRequest;
import cn.szhg.admin.domain.entity.request.MenuRequest;
import cn.szhg.admin.domain.service.SysMenuService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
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
     * 创建菜单
     * @param request 菜单请求参数（parentId为空时创建父菜单，不为空时创建子菜单）
     * @return 创建成功的菜单ID
     */
    @PostMapping
    public Result<String> createMenu(@RequestBody MenuRequest request) {
        // 根据parentId判断是创建父菜单还是子菜单
        if (request.getParentId() == null || request.getParentId().trim().isEmpty()) {
            // 创建父菜单，确保parentId为null
            request.setParentId(null);
        }
        String menuId = sysMenuService.createMenu(request);
        return Result.success(menuId);
    }

    /**
     * 更新菜单
     * @param request 菜单请求参数
     * @return 更新是否成功
     */
    @PutMapping
    public Result<Boolean> updateMenu(@RequestBody MenuRequest request) {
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

    /**
     * 上传菜单图标图片
     * @param file 图标图片文件
     * @param menuId 菜单ID（关联菜单表主键）
     * @return 上传结果，包含文件ID和访问路径
     */
    @PostMapping("/upload/image")
    public Result<Map<String, Object>> uploadIconImage(
            @RequestParam("file") MultipartFile file,
            @RequestParam("menuId") Long menuId) {
        return Result.success(sysMenuService.uploadMenuIcon(menuId, file));
    }
}
