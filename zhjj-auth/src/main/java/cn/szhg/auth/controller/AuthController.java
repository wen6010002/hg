package cn.szhg.auth.controller;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.stp.SaLoginModel;
import cn.dev33.satoken.stp.StpUtil;
import cn.szhg.api.user.request.UserQueryRequest;
import cn.szhg.api.user.request.UserRegisterRequest;
import cn.szhg.api.user.response.UserOperatorResponse;
import cn.szhg.api.user.response.UserQueryResponse;
import cn.szhg.api.user.response.data.UserInfo;
import cn.szhg.api.user.service.UserFacadeService;
import cn.szhg.auth.context.UseContext;
import cn.szhg.auth.exception.AuthException;
import cn.szhg.auth.param.LoginParam;
import cn.szhg.auth.param.RegisterParam;
import cn.szhg.auth.vo.LoginVO;
import cn.szhg.web.vo.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

import static cn.szhg.auth.exception.AuthErrorCode.USER_NOT_LOGIN;
import static cn.szhg.auth.exception.AuthErrorCode.VERIFICATION_CODE_WRONG;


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


    private static final String ROOT_CAPTCHA = "8888";

    /**
     * 默认登录超时时间：7天
     */
    private static final Integer DEFAULT_LOGIN_SESSION_TIMEOUT = 60 * 60 * 24 * 7;


//    @PostMapping("/register")
//    public Result<Boolean> register(@Valid @RequestBody RegisterParam registerParam) {
//
//        //fixme 为了方便，暂时直接跳过
//        if (!ROOT_CAPTCHA.equals(registerParam.getCaptcha())) {
//            //验证码校验
//            throw new AuthException(VERIFICATION_CODE_WRONG);
//        }
//
//        //注册
//        UserRegisterRequest userRegisterRequest = new UserRegisterRequest();
//        userRegisterRequest.setTelephone(registerParam.getTelephone());
//
//        UserOperatorResponse registerResult = userFacadeService.register(userRegisterRequest);
//        if (registerResult.getSuccess()) {
//            return Result.success(true);
//        }
//        return Result.error(registerResult.getResponseCode(), registerResult.getResponseMessage());
//    }

    /**
     * 登录方法
     *
     * @param loginParam 登录信息
     * @return 结果
     */
    @PostMapping("/login")
    public Result<LoginVO> login(@Valid @RequestBody LoginParam loginParam) {
        //fixme 为了方便，暂时直接跳过
//        if (!ROOT_CAPTCHA.equals(loginParam.getCaptcha())) {
//            //验证码校验
//            throw new AuthException(VERIFICATION_CODE_WRONG);
//
//        }

        //判断是注册还是登陆
        //查询用户信息
//        UserQueryRequest userQueryRequest = new UserQueryRequest(loginParam.getTelephone());
//        UserQueryResponse<UserInfo> userQueryResponse = userFacadeService.query(userQueryRequest);
//        UserInfo userInfo = userQueryResponse.getData();
//        if (userInfo == null) {
//            //需要注册
//            UserRegisterRequest userRegisterRequest = new UserRegisterRequest();
//            userRegisterRequest.setTelephone(loginParam.getTelephone());
//
//            UserOperatorResponse response = userFacadeService.register(userRegisterRequest);
//            if (response.getSuccess()) {
//                userQueryResponse = userFacadeService.query(userQueryRequest);
//                userInfo = userQueryResponse.getData();
//                StpUtil.login(userInfo.getUserId(), new SaLoginModel().setIsLastingCookie(loginParam.getRememberMe())
//                        .setTimeout(DEFAULT_LOGIN_SESSION_TIMEOUT));
//                StpUtil.getSession().set(userInfo.getUserId().toString(), userInfo);
//                LoginVO loginVO = new LoginVO(userInfo);
//                return Result.success(loginVO);
//            }
//
//            return Result.error(response.getResponseCode(), response.getResponseMessage());
//        } else {
//            //登录
//            StpUtil.login(userInfo.getUserId(), new SaLoginModel().setIsLastingCookie(loginParam.getRememberMe())
//                    .setTimeout(DEFAULT_LOGIN_SESSION_TIMEOUT));
//            StpUtil.getSession().set(userInfo.getUserId(), userInfo);
//            LoginVO loginVO = new LoginVO(userInfo);
//            return Result.success(loginVO);
//        }
        UserInfo userInfo = new UserInfo();
        userInfo.setUserId("1");
        userInfo.setUsername("admin");
        //登录
        StpUtil.login(userInfo.getUserId(), new SaLoginModel().setIsLastingCookie(loginParam.getRememberMe())
                .setTimeout(DEFAULT_LOGIN_SESSION_TIMEOUT));
        StpUtil.getSession().set(userInfo.getUserId(), userInfo);
        LoginVO loginVO = new LoginVO(userInfo);
        return Result.success(loginVO);
    }

    @PostMapping("/logout")
    public Result<Boolean> logout() {
        StpUtil.logout();
        return Result.success(true);
    }

    @GetMapping("/getUserInfo")
    public Result<UserInfo> getUserInfo() {
        String userId;

        userId = (String) StpUtil.getLoginId();

        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);

        return Result.success(user);
    }

    @GetMapping("/getCustomsCode")
    public Result<String> getCustomsCode() {
        try {
            return Result.success(UseContext.getCurrentCustomsCode());
        } finally {
            UseContext.removeCurrentCustomsCode();
        }
    }

}
