package cn.szhg.admin.controller.userManagement;

import cn.szhg.admin.domain.service.SysMenuService;
import cn.szhg.api.admin.request.MenuPageQueryRequest;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/menu")
public class MenuManagementController {
    private final SysMenuService sysMenuService;
    @GetMapping("/page")
    public Result<?> getPage(MenuPageQueryRequest request) {
        return Result.success(sysMenuService.pageQuery(request));
    }
}
