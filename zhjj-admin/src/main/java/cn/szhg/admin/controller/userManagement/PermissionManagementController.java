package cn.szhg.admin.controller.userManagement;

import cn.szhg.admin.domain.entity.SysPermission;
import cn.szhg.admin.domain.entity.request.PermissionCreateRequest;
import cn.szhg.admin.domain.entity.request.PermissionPageQueryRequest;
import cn.szhg.admin.domain.entity.request.PermissionUpdateRequest;
import cn.szhg.admin.domain.service.SysPermissionService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/system/permission")
public class PermissionManagementController {

    private final SysPermissionService sysPermissionService;

    /**
     * 分页查询权限列表
     * @param request 分页查询请求参数
     * @return 权限分页数据
     */
    @GetMapping("/page")
    public Result<?> getPage(PermissionPageQueryRequest request) {
        return Result.success(sysPermissionService.pageQuery(request));
    }

    /**
     * 根据ID查询权限详细信息
     * @param id 权限ID
     * @return 权限详细信息
     */
    @GetMapping("/{id}")
    public Result<SysPermission> getPermissionById(@PathVariable String id) {
        SysPermission permission = sysPermissionService.getById(id);
        if (permission == null) {
            return Result.error("PERMISSION_NOT_FOUND", "权限不存在");
        }
        return Result.success(permission);
    }

    /**
     * 创建权限
     * @param request 权限创建请求参数
     * @return 创建成功的权限ID
     */
    @PostMapping
    public Result<String> createPermission(@RequestBody PermissionCreateRequest request) {
        String permissionId = sysPermissionService.createPermission(request);
        return Result.success(permissionId);
    }

    /**
     * 更新权限
     * @param request 权限更新请求参数
     * @return 更新是否成功
     */
    @PutMapping
    public Result<Boolean> updatePermission(@RequestBody PermissionUpdateRequest request) {
        if (request.getId() == null || request.getId().trim().isEmpty()) {
            return Result.error("INVALID_PARAM", "权限ID不能为空");
        }
        boolean success = sysPermissionService.updatePermission(request);
        return Result.success(success);
    }

    /**
     * 删除权限（逻辑删除）
     * @param id 权限ID
     * @return 删除是否成功
     */
    @DeleteMapping("/{id}")
    public Result<Boolean> deletePermission(@PathVariable String id) {
        boolean success = sysPermissionService.deletePermission(id);
        return Result.success(success);
    }
}
