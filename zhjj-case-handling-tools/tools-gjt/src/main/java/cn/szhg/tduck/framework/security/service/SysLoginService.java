package cn.szhg.tduck.framework.security.service;

import cn.hutool.core.bean.BeanUtil;

import cn.szhg.tduck.common.entity.security.LoginUserEntity;
import cn.szhg.tduck.common.entity.security.SysUserVO;
import cn.szhg.tduck.common.exception.BaseException;
import cn.szhg.tduck.system.entity.SysUserEntity;
import cn.szhg.tduck.system.exception.UserPasswordNotMatchException;
import cn.szhg.tduck.system.service.SysUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * 登录校验方法
 *
 * @author tduck
 */
@Component
@RequiredArgsConstructor
public class SysLoginService {
    private final TokenService tokenService;
    private final AuthenticationManager authenticationManager;
    private final SysUserService userService;
    private final UserDetailsServiceImpl userDetailsService;

    /**
     * 登录验证
     *
     * @param username 用户名
     * @param password 密码
     * @return 结果
     */
    public String login(String username, String password) {
        // 用户验证
        Authentication authentication;
        try {
            // 该方法会去调用UserDetailsServiceImpl.loadUserByUsername
            authentication = authenticationManager
                    .authenticate(new UsernamePasswordAuthenticationToken(username, password));
        } catch (Exception e) {
            if (e instanceof BadCredentialsException) {
                throw new UserPasswordNotMatchException("用户不存在/密码错误");
            } else {
                throw new BaseException(e.getMessage());
            }
        }
        LoginUserEntity loginUser = (LoginUserEntity) authentication.getPrincipal();
        recordLoginInfo(loginUser.getUser());
        // 生成token
        return tokenService.createToken(loginUser);
    }

    /**
     * 通过用户名进行登录验证
     *
     * @param username 用户名
     * @return 结果
     */
    public String loginByUsername(String username) {
        // 获取账号
        SysUserEntity account = userService.getUserByUsername(username);
        // 用户验证
        LoginUserEntity loginUser = (LoginUserEntity) userDetailsService.createLoginUser(account);
        recordLoginInfo(loginUser.getUser());
        // 生成token
        return tokenService.createToken(loginUser);
    }

    /**
     * 记录登录信息
     *
     * @param user 登录用户的数据
     */
    public void recordLoginInfo(SysUserVO user) {
        user.setLoginDate(LocalDateTime.now());
        SysUserEntity sysUserEntity = BeanUtil.toBean(user, SysUserEntity.class);
        sysUserEntity.setCreateBy(user.getId());
        userService.updateById(sysUserEntity);
    }
}
