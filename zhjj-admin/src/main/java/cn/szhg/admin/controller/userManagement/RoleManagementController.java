package cn.szhg.admin.controller.userManagement;

import cn.szhg.admin.domain.entity.SysRole;
import cn.szhg.admin.domain.entity.request.AuthPermissionRequest;
import cn.szhg.admin.domain.service.SysAuthorizationService;
import cn.szhg.admin.domain.service.SysRoleService;
import cn.szhg.api.admin.request.RolePageQueryRequest;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/system/role")
public class RoleManagementController {
    private final SysRoleService sysRoleService;
    private final SysAuthorizationService sysAuthorizationService;

    /**
     * 分页查询角色列表（包含用户数量统计）
     * @param request 分页查询请求参数
     * @return 角色分页数据
     */
    @GetMapping("/page")
    public Result<?> getPage(RolePageQueryRequest request) {
        return Result.success(sysRoleService.pageQueryWithUsersCount(request));
    }

    /**
     * 添加角色
     * @param roleInfo 角色信息
     * @return 添加结果
     */
    @PostMapping("/addRole")
    public Result<?> addRole(@RequestBody RoleInfo roleInfo) {
        if(sysRoleService.addRole(roleInfo)) return Result.success("添加角色成功");
        return Result.error("500", "添加角色失败");
    }

    /**
     * 删除角色
     * @param roleId 角色ID
     * @return 删除结果
     */
    @DeleteMapping("/deleteRole")
    public Result<?> deleteRole(@RequestParam String roleId) {
        if (sysRoleService.deleteRole(roleId)) return Result.success("删除角色成功");
        return Result.error("500", "删除角色失败");
    }

    /**
     * 更新角色信息
     * @param sysRole 角色实体
     * @return 更新结果
     */
    @PutMapping("/updateRole")
    public Result<?> updateRole(@RequestBody SysRole sysRole) {
        if (sysRoleService.updateRole(sysRole)) return Result.success("更新角色成功");
        return Result.error("500", "更新角色失败");
    }

    /**
     * 获取角色已授权的权限（支持按条件筛选）
     * @param roleId 角色ID
     * @param name 权限名称（可选，模糊查询）
     * @param permit 权限标识（可选，模糊查询）
     * @param type 权限类型（可选，精确匹配）
     * @return 角色的权限授权信息（包含筛选后的权限列表和该角色已有的权限ID）
     */
    @GetMapping("/authPermission")
    public Result<?> authPermission(@RequestParam String roleId,
                                    @RequestParam(required = false) String name,
                                    @RequestParam(required = false) String permit,
                                    @RequestParam(required = false) String type) {
        return Result.success(sysAuthorizationService.authPermission(roleId, name, permit, type));
    }

    /**
     * 为角色授权权限
     * @param request 权限授权请求参数
     * @return 授权结果
     */
    @PostMapping("/authPermission")
    public Result<?> authPermission(@RequestBody AuthPermissionRequest request) {
        if (sysAuthorizationService.authPermission(request)) return Result.success("授权权限成功");
        return Result.error("500", "授权权限失败");
    }
}
