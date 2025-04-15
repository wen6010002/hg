package cn.szhg.tduck.framework.security.controller;


import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.validator.ValidatorUtils;
import cn.szhg.tduck.framework.security.service.SysRegisterService;
import cn.szhg.tduck.system.request.RegisterRequest;
import cn.szhg.tduck.system.util.PasswordUtils;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * 注册验证
 *
 * @author tduck
 */
@Tag(name = "注册验证模块(停用)")
@RestController
@RequiredArgsConstructor
public class SysRegisterController {
    private final SysRegisterService registerService;

    /**
     * 注册方法
     *
     * @param request 注册信息
     * @return 结果
     */
    @PostMapping("/register")
    public Result register(@Validated @RequestBody RegisterRequest request) {
        PasswordUtils.checkPassword(request.getPassword());
        ValidatorUtils.validateEntity(request);
        return registerService.register(request);
    }
}
