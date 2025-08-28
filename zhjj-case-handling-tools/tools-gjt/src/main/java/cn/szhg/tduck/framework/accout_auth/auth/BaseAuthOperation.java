package cn.szhg.tduck.framework.accout_auth.auth;

import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.CharUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

import cn.szhg.tduck.common.constant.CommonConstants;
import cn.szhg.tduck.common.util.JsonUtils;
import cn.szhg.tduck.framework.accout_auth.entity.UserAuthorizeEntity;
import cn.szhg.tduck.framework.accout_auth.entity.enums.AuthTypeEnum;
import cn.szhg.tduck.framework.accout_auth.service.UserAuthorizeService;
import cn.szhg.tduck.framework.accout_auth.service.extra.UserAuthorizeExtraService;
import cn.szhg.tduck.framework.envconfig.service.SysEnvConfigService;
import lombok.extern.slf4j.Slf4j;
import me.zhyd.oauth.model.AuthCallback;
import me.zhyd.oauth.model.AuthResponse;
import me.zhyd.oauth.request.AuthRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * @author : tduck
 * 基础授权操作
 * 2023/03/07 11:38
 **/
@Slf4j
public abstract class BaseAuthOperation {

    @Autowired
    protected SysEnvConfigService sysEnvConfigService;

    @Autowired
    protected UserAuthorizeService userAuthorizeService;

    @Autowired
    protected UserAuthorizeExtraService userAuthorizeExtraService;


    protected AuthRequest authRequest;

    /**
     * 获取授权地址
     *
     * @return 授权地址
     */
    public abstract String getAuthorizeUrl();


    /**
     * 授权登录
     *
     * @param callback 回调信息
     * @return 授权信息
     */
    public abstract UserAuthorizeEntity authLogin(AuthCallback callback);


    /**
     * 绑定授权信息
     *
     * @param callback 解析过得授权信息
     * @param userId   用户id
     * @return 授权信息
     */
    public abstract UserAuthorizeEntity bindAuthInfo(JSONObject callback, String userId);


    /**
     * 是否开启免注册登录
     */
    public boolean isOpenNotRegisterLogin() {
        return BooleanUtil.isTrue(sysEnvConfigService.getSystemEnvConfig().getAllowThirdPartyLogin());
    }


    /**
     * 解析用户信息
     *
     * @param callback callback
     * @return 用户信息
     */
    public JSONObject parseAuthInfo(AuthCallback callback) {
        AuthRequest authRequest = getAuthRequest();
        AuthResponse login = authRequest.login(callback);
        Object data = login.getData();
        if (data == null) {
            return null;
        }
        log.debug("授权权登录返回数据:{}", JsonUtils.objToJson(data));
        return JSONUtil.parseObj(data);
    }

    /**
     * 获取授权请求
     *
     * @return 授权请求
     */
    public abstract AuthRequest getAuthRequest();

    /**
     * 保存授权信息
     *
     * @param userId   用户id
     * @param username 用户名
     * @param openId   三方平台的Id
     * @param authType 授权类型
     * @param entries  授权信息
     * @return 授权信息
     */
    public UserAuthorizeEntity saveAuthInfo(String userId, String openId, String unionId, String username, AuthTypeEnum authType, JSONObject entries) {
        UserAuthorizeEntity userAuthorizeEntity = new UserAuthorizeEntity();
        userAuthorizeEntity.setUserId(userId);
        userAuthorizeEntity.setOpenId(openId);
        userAuthorizeEntity.setType(authType);
        userAuthorizeEntity.setUserInfo(entries);
        userAuthorizeEntity.setUsername(username);
        userAuthorizeEntity.setUnionId(unionId);
        userAuthorizeEntity.setUpdateTime(LocalDateTime.now());
        userAuthorizeService.save(userAuthorizeEntity);
        return userAuthorizeEntity;
    }

    /**
     * 获取授权信息是否存在
     */
    public UserAuthorizeEntity getAuthInfo(String openId, AuthTypeEnum authType) {
        return userAuthorizeService.getByTypeAndId(authType, openId);
    }


    /**
     * 免注册登录
     */
    @Transactional(rollbackFor = Exception.class)
    public UserAuthorizeEntity notRegisterLogin(UserAuthorizeEntity userAuthorizeEntity, String openId, String realname, JSONObject authCallback) {
        // 开启了免注册登录
        if (isOpenNotRegisterLogin() && ObjUtil.isNull(userAuthorizeEntity)) {
            // 创建用户
            String userId = userAuthorizeExtraService.createUser(new UserAuthorizeEntity(openId, realname, StrUtil.EMPTY));
            return bindAuthInfo(authCallback, userId);
        }
        return userAuthorizeEntity;
    }


    /**
     * 查询基础域名
     */
    public String getBaseDomain() {
        // 查询基础域名
        String webBaseUrl = StrUtil.emptyToDefault(sysEnvConfigService.getSystemEnvConfig().getWebBaseUrl(), CommonConstants.URL_SEPARATOR);
        // 是否是/结尾
        if (!StrUtil.endWith(webBaseUrl, CharUtil.SLASH)) {
            return webBaseUrl + CharUtil.SLASH;
        }
        return webBaseUrl;
    }

}
