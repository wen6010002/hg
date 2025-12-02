package cn.szhg.admin.controller.userManagement;

import cn.szhg.admin.domain.service.SysRoleService;
import cn.szhg.api.admin.request.RolePageQueryRequest;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/role")
public class RoleManagementController {
    private final SysRoleService sysRoleService;
    @GetMapping("/page")
    public Result<?> getPage(RolePageQueryRequest request) {
        return Result.success(sysRoleService.pageQuery(request));
    }
}
