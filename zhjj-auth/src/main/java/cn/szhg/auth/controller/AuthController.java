package cn.szhg.auth.controller;

import cn.dev33.satoken.stp.StpUtil;
import cn.gov.customs.casp.sdk.h4a.sso.passport.Ticket;
import cn.szhg.api.admin.response.data.MenhuMenuVo;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.auth.domain.dto.LoginParam;
import cn.szhg.auth.domain.service.AuthService;
import cn.szhg.auth.domain.vo.LoginVO;
import cn.szhg.auth.infrastructure.config.LoginConfig;
import cn.szhg.base.validator.IsCustomsCode;
import cn.szhg.web.vo.Result;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;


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

    private final AuthService authService;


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
//        // 登录成功后直接从cookies中获取关号
//        if (PassportManager.isLogin(httpServletRequest, httpServletResponse)) {
//            // 当登录成功后，通过cookie获取票据信息
//            CookieCenter cc = new CookieCenter(httpServletRequest, httpServletResponse);
//            Ticket t = cc.getCookies();
//            if (t != null) {
//                return Result.success(t.getLn());
//            }
//        }
//        return Result.success(null);
        return Result.success("5317901");
    }

    /**
     * 通过发送验证码
     *
     *  @param customsCode 关号
     */
    @GetMapping("/sendCaptcha")
    public Result<Boolean> sendCaptcha(@IsCustomsCode String customsCode) {
        return Result.success(authService.generateAndSendCaptcha(customsCode));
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

    /**
     * 获取当前登录用户信息
     *
     * @return 结果
     */
    @GetMapping("/getUserInfo")
    public Result<UserInfo> getUserInfo() {
        String userId;
        userId = (String) StpUtil.getLoginId();
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);
        return Result.success(user);
    }


    /**
     * 获取当前登录用户信息
     *
     * @return 结果
     */
    @GetMapping("/menu/menhu")
    public Result<List<MenhuMenuVo>> getMenhuMenu(@RequestParam("id") String id) {
        return Result.success(authService.getMenhuMenu());
    }


}
