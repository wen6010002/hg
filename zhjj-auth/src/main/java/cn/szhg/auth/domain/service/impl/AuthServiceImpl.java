package cn.szhg.auth.domain.service.impl;

import cn.dev33.satoken.stp.SaLoginModel;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.RandomUtil;
import cn.szhg.api.admin.response.data.MenhuMenuVo;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.service.SysMenuFacadeService;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.api.notice.service.NoticeFacadeService;
import cn.szhg.auth.domain.dto.LoginParam;
import cn.szhg.auth.domain.service.AuthService;
import cn.szhg.auth.domain.vo.LoginVO;
import cn.szhg.auth.infrastructure.exception.AuthErrorCode;
import cn.szhg.auth.infrastructure.exception.AuthException;
import cn.szhg.base.exception.SystemException;
import cn.szhg.base.response.SingleResponse;
import cn.szhg.base.utils.IPUtil;
import cn.szhg.limiter.SlidingWindowRateLimiter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.redisson.api.RBucket;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.Duration;
import java.util.List;

import static cn.szhg.auth.domain.constant.CacheNameConstant.*;
import static cn.szhg.base.exception.BizErrorCode.SEND_NOTICE_DUPLICATED;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-14 17:26
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final RedissonClient redissonClient;

    private final SysUserFacadeService userFacadeService;

    private final NoticeFacadeService noticeFacadeService;

    private final SysMenuFacadeService sysMenuFacadeService;

    private final SlidingWindowRateLimiter slidingWindowRateLimiter;

    public Boolean testFlag =  true ;


    /**
     * 默认登录超时时间：7天
     */
    private static final Integer DEFAULT_LOGIN_SESSION_TIMEOUT = 60 * 60 * 24;

    @Override
    public LoginVO login(LoginParam loginParam) {
        //1. 校验验证码
        RBucket<String> captchaBucket = redissonClient.getBucket(CAPTCHA_KEY + loginParam.getUsername());
        String captcha = captchaBucket.get();

        Assert.isTrue(StringUtils.isNotBlank(captcha), () -> new AuthException(AuthErrorCode.CAPTCHA_NOT_SEND));
        captcha = captcha.trim();
        Assert.isTrue(StringUtils.equalsIgnoreCase(captcha, loginParam.getCaptcha()), () -> new AuthException(AuthErrorCode.VERIFICATION_CODE_WRONG));

        //2. 获取用户信息
        SingleResponse<UserInfo> userInfoResponse = userFacadeService.getUserInfoByUsername(loginParam.getUsername());
        Assert.isTrue(userInfoResponse != null && userInfoResponse.getSuccess(), () -> new AuthException(AuthErrorCode.USER_NOT_EXIST));
        UserInfo userInfo = userInfoResponse.getData();

        //3. 登录
        StpUtil.login(userInfo.getUserId(), new SaLoginModel().setIsLastingCookie(loginParam.getRememberMe())
                .setTimeout(DEFAULT_LOGIN_SESSION_TIMEOUT));

        StpUtil.getSession().set(userInfo.getUserId(), userInfo);
        //删除验证码缓存
        captchaBucket.delete();
        return new LoginVO(userInfo);
    }

    @Override
    public boolean logout() {
        StpUtil.logout();
        return true;
    }

    @Override
    public boolean generateAndSendCaptcha(String customCode) {
        //1. 对登录的用户id限流
        String ip = IPUtil.getIpAddress(((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest());
        Assert.isTrue(StringUtils.isNotBlank(ip), () -> new AuthException(AuthErrorCode.IP_NOT_EXIST));
        Assert.isTrue(slidingWindowRateLimiter.tryAcquire(CAPTCHA_RESEND_KEK + ip, 1, CAPTCHA_RESEND_TIME), () -> new AuthException(SEND_NOTICE_DUPLICATED));

        //2. 对验证码发送的关号限流
        Assert.isTrue(slidingWindowRateLimiter.tryAcquire(CAPTCHA_RESEND_KEK + customCode, 1, CAPTCHA_RESEND_TIME), () -> new SystemException(SEND_NOTICE_DUPLICATED));

        //3. 校验用户信息
        SingleResponse<UserInfo> userInfoResponse = userFacadeService.getUserInfoByUsername(customCode);
        Assert.isTrue(userInfoResponse != null && userInfoResponse.getSuccess(), () -> new AuthException(AuthErrorCode.USER_NOT_EXIST));
        UserInfo userInfo = userInfoResponse.getData();
        Assert.isTrue(StringUtils.isNotBlank(userInfo.getUserSantongyiId()), () -> new AuthException(AuthErrorCode.USER_SANTONGYI_ID_NOT_EXIST));
        //4. 生成验证码
        String code = RandomUtil.randomNumbers(4);
        //5. 存储验证码
        RBucket<String> captchaBucket = redissonClient.getBucket(CAPTCHA_KEY + customCode);
        captchaBucket.set(code, Duration.ofSeconds(CAPTCHA_EXPIRE_TIME));
        String value = captchaBucket.get();
        log.info("验证码：{}", value);
        log.info("验证码：{}", value);
        log.info("验证码：{}", value);
        log.info("验证码：{}", value);
        //6. 发送验证码
        boolean b = Boolean.TRUE;
        if (!testFlag){
            b = noticeFacadeService.sendMsg(userInfo.getUserSantongyiId(), customCode, code);
        }
        if (!b) {
            //7. 发送验证码失败，删除验证码
            captchaBucket.delete();
            throw new AuthException(AuthErrorCode.SEND_CAPTCHA_FAIL);
        }
        //8. 发送验证码成功，返回成功
        return true;
    }

    @Override
    public List<MenhuMenuVo>  getMenhuMenu() {
        return sysMenuFacadeService.getMenhuMenusByUserId(String.valueOf(StpUtil.getLoginId())).getDatas();
    }
}
