package cn.szhg.admin.controller.userManagement;

import cn.szhg.admin.domain.entity.SysRole;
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
}
