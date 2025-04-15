package cn.szhg.auth.domain.service;

import cn.szhg.auth.domain.dto.LoginParam;
import cn.szhg.auth.domain.vo.LoginVO;

/**
 * 用户认证服务
 *
 * @author 30597
 * @since 2025-04-14 17:05
 */
public interface AuthService {

    /**
     * 用户登录
     *
     * @param loginParam 登录参数
     * @return 登录结果
     */
    LoginVO login(LoginParam loginParam);

    /**
     * 用户登出
     */
    boolean logout();

    /**
     * 发送验证码
     *
     * @param customCode 自定义验证码
     * @return 是否发送成功
     */
    boolean generateAndSendCaptcha(String customCode);
}
