package cn.szhg.tduck.framework.security.service;

import cn.hutool.core.util.ObjectUtil;

import cn.szhg.tduck.common.constant.CommonConstants;
import cn.szhg.tduck.common.entity.security.LoginUserEntity;
import cn.szhg.tduck.common.entity.security.SysUserVO;
import cn.szhg.tduck.common.exception.BaseException;
import cn.szhg.tduck.common.util.JsonUtils;
import cn.szhg.tduck.system.constant.enums.SystemStatusEnum;
import cn.szhg.tduck.system.entity.SysUserEntity;
import cn.szhg.tduck.system.service.SysUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * 用户验证处理
 *
 * @author smalljop
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final SysUserService userService;

    private final SysPermissionService permissionService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SysUserEntity user = userService.getUserByUsername(username);
        if (ObjectUtil.isNull(user)) {
            log.info("登录用户：{} 不存在.", username);
            throw new UsernameNotFoundException("登录用户：" + username + " 不存在");
        } else if (SystemStatusEnum.DELETED.getCode().equals(user.getStatus())
                || CommonConstants.FLAG_YES.equals(user.getDelFlag())) {
            log.info("登录用户：{} 已被删除.", username);
            throw new BaseException("对不起，您的账号：" + username + " 已被删除");
        } else if (SystemStatusEnum.DISABLE.getCode().equals(user.getStatus())) {
            log.info("登录用户：{} 已被停用.", username);
            throw new BaseException("对不起，您的账号：" + username + " 已停用");
        }
        return createLoginUser(user);
    }

    public UserDetails createLoginUser(SysUserEntity user) {
        SysUserVO sysUserVO = JsonUtils.jsonToObj(JsonUtils.objToJson(user), SysUserVO.class);
        sysUserVO.setPassword(user.getPassword());
        return new LoginUserEntity(sysUserVO, permissionService.getMenuPermission(sysUserVO));
    }
}
