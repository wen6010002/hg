package cn.szhg.admin.controller.userManagement;

import cn.szhg.admin.domain.service.SysAuthorizationService;
import cn.szhg.admin.domain.service.SysDeptService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.domain.entity.request.AuthRoleRequest;
import cn.szhg.api.admin.request.UserPageQueryRequest;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/system/user")
public class UserManagementController {

    private final SysDeptService sysDeptService;

    private final SysUserService sysUserService;

    private final SysAuthorizationService sysAuthorizationService;

    /**
     * 获取部门树结构
     * @return 部门树结构数据
     */
    @GetMapping("/treeSelect")
    public Result<?> treeSelect() {
        return Result.success(sysDeptService.getAllDeptTreeList());
    }

    /**
     * 分页查询用户
     * @param request 搜索参数
     * @return 用户列表
     */
    @GetMapping("/page")
    public Result<?> getPage(UserPageQueryRequest request, @RequestParam(required = false) String deptId) {
        return Result.success(sysUserService.pageQuery(request, deptId));
    }

    /**
     * 获取单一用户已经授权的角色
     * @param userId 用户ID
     * @return 用户的角色授权信息
     */
    @GetMapping("/authRole")
    public Result<?> authRole(@RequestParam String userId) {
        return Result.success(sysAuthorizationService.authRole(userId));
    }

    /**
     * 获取单一用户已经授权数据权限
     */
    @GetMapping("/authData")
    public Result<?> authData(@RequestParam String userId) {
        return Result.success(sysAuthorizationService.authData(userId));
    }

    /**
     * 获取多角色字符信息
     * @return 多角色字符数据
     */
    @GetMapping("/multChar")
    public Result<?> multChar() {
        return Result.success(sysAuthorizationService.multChar());
    }

    /**
     * 获取所有用户的树形结构列表
     * @return 用户树形结构数据
     */
    @GetMapping("/multUser")
    public Result<?> multUser() {
        return Result.success(sysUserService.getAllUserTreeList());
    }

    /**
     * 为用户授权角色
     * @param request 角色授权请求参数
     * @return 授权结果
     */
    @PostMapping("/authRole")
    public Result<?> authRole(@RequestBody AuthRoleRequest request) {
        if(sysAuthorizationService.authRole(request)) return Result.success("添加角色成功");
        return Result.error("500", "添加角色失败");
    }

    /**
     * 为用户授权数据权限
     */
    @PostMapping("/authData")
    public Result<?> authData(@RequestBody AuthRoleRequest request) {
        if(sysAuthorizationService.authData(request)) return Result.success("添加数据权限成功");
        return Result.error("500", "添加数据权限失败");
    }

    /**
     * 批量为用户授权多个角色
     * @param request 批量角色授权请求参数
     * @return 授权结果
     */
    @PostMapping("multAuthRole")
    public Result<?> multAuthRole(@RequestBody AuthRoleRequest request) {
        if(sysAuthorizationService.multAuthRole(request)) return Result.success("添加角色成功");
        return Result.error("500", "添加角色失败");
    }
}
