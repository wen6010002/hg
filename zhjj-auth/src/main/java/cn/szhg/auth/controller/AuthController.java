package cn.szhg.auth.controller;

import cn.dev33.satoken.stp.SaLoginModel;
import cn.dev33.satoken.stp.StpUtil;
import cn.gov.customs.casp.sdk.h4a.sso.passport.Ticket;
import cn.gov.customs.casp.sdk.h4a.sso.passport.util.CookieCenter;
import cn.gov.customs.casp.sdk.h4a.sso.passport.util.PassportManager;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.auth.context.UseContext;
import cn.szhg.auth.domain.dto.LoginParam;
import cn.szhg.auth.domain.service.AuthService;
import cn.szhg.auth.infrastructure.config.LoginConfig;
import cn.szhg.auth.infrastructure.exception.AuthErrorCode;
import cn.szhg.auth.infrastructure.exception.AuthException;
import cn.szhg.auth.domain.vo.LoginVO;
import cn.szhg.base.response.SingleResponse;
import cn.szhg.base.validator.IsCustomsCode;
import cn.szhg.web.vo.Result;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;


/**
 * 认证相关接口
 *
 * @author szdx Hollis
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private StringRedisTemplate redisTemplate;


    @Autowired
    private AuthService authService;


    /**
     * 获取当前登录用户的关号
     * <p>
     * filter拦截->跳转到三统系统->MyPassPortSSO获取ticket->存入cookie->自定义登录回调->当前接口->获取cookie->返回关号
     *
     * @see LoginConfig#loggingFilter()
     * @see cn.szhg.auth.infrastructure.config.MyPassPortSSO#Login(Ticket, HttpServletRequest, HttpServletResponse, String)
     */
    @GetMapping("/getCustomsCode")
    public Result<String> getCustomsCode(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        // 登录成功后直接从cookies中获取关号
        if (PassportManager.isLogin(httpServletRequest, httpServletResponse)) {
            // 当登录成功后，通过cookie获取票据信息
            CookieCenter cc = new CookieCenter(httpServletRequest, httpServletResponse);
            Ticket t = cc.getCookies();
            if (t != null) {
                return Result.success(t.getLn());
            }
        }
        return Result.success(null);
    }

    @GetMapping("/sendCaptcha")
    public Result<Boolean> sendCaptcha(@IsCustomsCode String customsCode) {
        boolean b = authService.generateAndSendCaptcha(customsCode);
        return Result.success(b);
    }

    /**
     * 登录方法
     *
     * @param loginParam 登录信息
     * @return 结果
     */
    @PostMapping("/login")
    public Result<LoginVO> login(@Valid @RequestBody LoginParam loginParam) {
        return Result.success(authService.login(loginParam));
    }

    /**
     * 登出逻辑
     *
     * @see cn.szhg.auth.infrastructure.config.LoginConfig#logOffServlet
     */
    @PostMapping("/logout")
    public Result<Boolean> logout() {
        return Result.success(authService.logout());
    }

    @GetMapping("/getUserInfo")
    public Result<UserInfo> getUserInfo() {
        String userId;

        userId = (String) StpUtil.getLoginId();

        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);

        return Result.success(user);
    }


}
