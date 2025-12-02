package cn.szhg.admin.controller;

import cn.szhg.api.admin.service.SysMenuFacadeService;
import cn.szhg.api.admin.service.SysUserModelCustomsFacadeService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("admin")
@RequiredArgsConstructor
public class TestController{

    private final SysUserModelCustomsFacadeService sysUserModelCustomsFacadeService;
    @GetMapping("test")
    public Result<?> test() {
        return Result.success(sysUserModelCustomsFacadeService.getUserModelCustomsInfosByUserId("1912039934509432836").getDatas());
    }
}

