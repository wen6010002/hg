package cn.szhg.tduck.framework.accout_auth.service.extra;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.entity.security.LoginUserEntity;
import cn.szhg.tduck.common.exception.BusinessException;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.framework.accout_auth.entity.UserAuthorizeEntity;
import cn.szhg.tduck.framework.accout_auth.entity.enums.AuthTypeEnum;
import cn.szhg.tduck.framework.accout_auth.service.UserAuthorizeService;
import cn.szhg.tduck.framework.security.service.SysRegisterService;
import cn.szhg.tduck.framework.security.service.TokenService;
import cn.szhg.tduck.framework.security.service.UserDetailsServiceImpl;
import cn.szhg.tduck.system.entity.SysUserEntity;
import cn.szhg.tduck.system.request.RegisterRequest;
import cn.szhg.tduck.system.service.SysUserService;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Map;

/**
 * 扩展类
 *
 * @author : tduck
 * @since :  2023/04/12 11:55
 **/
@Component
@RequiredArgsConstructor
@Service
public class UserAuthorizeExtraService {

    private final UserAuthorizeService userAuthorizeService;
    private final SysRegisterService sysRegisterService;
    private final TokenService tokenService;
    private final UserDetailsServiceImpl userDetailsService;
    private final SysUserService sysUserService;

    /**
     * 创建用户
     *
     * @param entity 用户授权信息
     * @return 用户ID
     */
    public String createUser(UserAuthorizeEntity entity) {
        String userId = null;
        // 如果是微信授权，需要先判断是否已经创建过用户 一个微信号 不同生态的openid不一样 但是unionId是一样的 避免重复创建用户
        ArrayList<AuthTypeEnum> authTypeEnums = CollectionUtil.newArrayList(AuthTypeEnum.WECHAT_MP, AuthTypeEnum.WECHAT_MINI_APP, AuthTypeEnum.WECHAT_OPEN);
        if (authTypeEnums.contains(entity.getType()) && StrUtil.isNotEmpty(entity.getUnionId())) {
            // 是否找到用户
            UserAuthorizeEntity authorize = userAuthorizeService.getOne(Wrappers.<UserAuthorizeEntity>lambdaQuery()
                    .eq(UserAuthorizeEntity::getUnionId, entity.getUnionId()));
            if (authorize != null) {
                userId = authorize.getUserId();
            }
        }
        // 存在用户了就不在创建
        if (userId == null) {
            // 创建用户
            // 检查用户名是否存在
            SysUserEntity userEntity = sysUserService.getUserByUsername(entity.getOpenId());
            if (ObjectUtil.isNotNull(userEntity)) {
                return userEntity.getId();
            }
            // 创建用户
            RegisterRequest request = new RegisterRequest();
            // 使用opeId 保证唯一性
            request.setUsername(entity.getOpenId());
            request.setRealname(entity.getUsername());
            Result<String> register = sysRegisterService.register(request);
            if (register.isSuccess()) {
                return register.getData();
            } else {
                throw new BusinessException(register.getMsg());
            }
        }
        return userId;
    }


    /**
     * 生成用户的token
     *
     * @param userId 用户id
     * @return token
     */
    public Result<Map<String, Object>> genUserToken(String userId) {
        SysUserEntity account = sysUserService.getUserByUserId(userId);
        // 用户验证
        LoginUserEntity loginUser = (LoginUserEntity) userDetailsService.createLoginUser(account);
        // 生成token
        String token = tokenService.createToken(loginUser);
        Map<String, Object> result = MapUtil.newHashMap();
        result.put("token", token);
        //token过期时间
        result.put("expired", loginUser.getExpireTime());
        result.put("user", loginUser.getUser());
        return Result.success(result);
    }

}
