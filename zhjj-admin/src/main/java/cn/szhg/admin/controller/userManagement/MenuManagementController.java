package cn.szhg.admin.controller.userManagement;

import cn.szhg.admin.domain.service.SysMenuService;
import cn.szhg.admin.domain.entity.request.MenuPageQueryRequest;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
