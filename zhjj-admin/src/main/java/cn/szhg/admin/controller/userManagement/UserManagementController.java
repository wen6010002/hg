package cn.szhg.admin.controller.userManagement;

import cn.szhg.admin.domain.service.SysAuthRoleService;
import cn.szhg.admin.domain.service.SysDeptService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.api.admin.request.AuthRoleRequest;
import cn.szhg.api.admin.request.UserPageQueryRequest;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserManagementController {

    private final SysDeptService sysDeptService;

    private final SysUserService sysUserService;

    private final SysAuthRoleService sysAuthRoleService;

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

    @GetMapping("/authRole")
    public Result<?> authRole(@RequestParam String userId) {
        return Result.success(sysAuthRoleService.authRole(userId));
    }

    @GetMapping("/multChar")
    public Result<?> multChar() {
        return Result.success(sysAuthRoleService.multChar());
    }

    @GetMapping("/multUser")
    public Result<?> multUser() {
        return Result.success(sysUserService.getAllUserTreeList());
    }


    @PostMapping("/authRole")
    public Result<?> authRole(@RequestBody AuthRoleRequest request) {
        if(sysAuthRoleService.authRole(request)) return Result.success("添加角色成功");
        return Result.error("500", "添加角色失败");
    }

    @PostMapping("multAuthRole")
    public Result<?> multAuthRole(@RequestBody AuthRoleRequest request) {
        if(sysAuthRoleService.multAuthRole(request)) return Result.success("添加角色成功");
        return Result.error("500", "添加角色失败");
    }
}
