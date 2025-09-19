package cn.szhg.auth.domain.service;

import cn.szhg.api.admin.response.data.MenhuMenuVo;
import cn.szhg.auth.domain.dto.LoginParam;
import cn.szhg.auth.domain.vo.LoginVO;

import java.util.List;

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


    /**
     * 获取门户菜单
     *
     * @return 当前用户对应的门户信息
     */
    List<MenhuMenuVo> getMenhuMenu();
}
