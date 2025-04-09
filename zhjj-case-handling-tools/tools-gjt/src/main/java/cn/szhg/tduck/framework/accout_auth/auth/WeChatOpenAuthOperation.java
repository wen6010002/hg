//package cn.szhg.tduck.framework.accout_auth.auth;
//
//import cn.hutool.core.util.ObjUtil;
//import cn.hutool.core.util.ObjectUtil;
//import cn.hutool.core.util.StrUtil;
//import cn.hutool.json.JSONObject;
//import cn.szhg.tduck.common.util.JsonUtils;
//import cn.szhg.tduck.common.constant.ConfigConstants;
//import cn.szhg.tduck.common.exception.BaseException;
//import cn.szhg.tduck.framework.accout_auth.entity.UserAuthorizeEntity;
//import cn.szhg.tduck.framework.accout_auth.entity.enums.AuthTypeEnum;
//import cn.szhg.tduck.framework.envconfig.entity.event.EnvConfigRefreshEvent;
//import jakarta.annotation.PostConstruct;
//import lombok.extern.slf4j.Slf4j;
//import me.zhyd.oauth.config.AuthConfig;
//import me.zhyd.oauth.model.AuthCallback;
//import me.zhyd.oauth.request.AuthRequest;
//import me.zhyd.oauth.request.AuthWeChatOpenRequest;
//import me.zhyd.oauth.utils.AuthStateUtils;
//import org.springframework.context.event.EventListener;
//import org.springframework.scheduling.annotation.Async;
//import org.springframework.stereotype.Component;
//import org.springframework.transaction.annotation.Transactional;
//
///**
// * @author : tduck
// * 微信开放平台授权操作
// **/
//@Slf4j
//@Component("wechatOpenAuthOperation")
//public class WeChatOpenAuthOperation extends BaseAuthOperation {
//
//
//    @Override
//    public String getAuthorizeUrl() {
//        AuthRequest authRequest = getAuthRequest();
//        return authRequest.authorize(AuthStateUtils.createState());
//    }
//
//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public UserAuthorizeEntity authLogin(AuthCallback callback) {
//        JSONObject entries = parseAuthInfo(callback);
//        String openId = entries.getByPath("token.openId", String.class);
//        String unionId = entries.getByPath("token.unionId", String.class);
//        String realname = entries.getStr("nickname");
//        // 参考文档 https://justauth.wiki/guide/oauth/wechat_open/#_2-4-%E4%BB%A5%E4%B8%8A%E5%AE%8C%E6%95%B4%E4%BB%A3%E7%A0%81%E5%A6%82%E4%B8%8B
//        UserAuthorizeEntity authInfo = getAuthInfo(openId, AuthTypeEnum.WECHAT_OPEN);
//        // 开启了免注册登录
//        if (isOpenNotRegisterLogin() && ObjUtil.isNull(authInfo)) {
//            // 创建用户
//            String userId = userAuthorizeExtraService.createUser(new UserAuthorizeEntity(openId, realname, StrUtil.EMPTY));
//            return bindAuthInfo(entries, userId);
//        }
//        return authInfo;
//    }
//
//    /**
//     * 免注册登录
//     */
//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public UserAuthorizeEntity notRegisterLogin(UserAuthorizeEntity userAuthorizeEntity, String openId, String realname, JSONObject authCallback) {
//        // 开启了免注册登录
//        if (isOpenNotRegisterLogin() && ObjUtil.isNull(userAuthorizeEntity)) {
//            // 创建用户
//            String userId = userAuthorizeExtraService.createUser(new UserAuthorizeEntity(openId, realname, StrUtil.EMPTY));
//            return bindAuthInfo(authCallback, userId);
//        }
//        return userAuthorizeEntity;
//    }
//
//
//    @Override
//    public UserAuthorizeEntity bindAuthInfo(JSONObject callback, String userId) {
//        String openId = callback.getByPath("token.openId", String.class);
//        String unionId = callback.getByPath("token.unionId", String.class);
//        String nickname = callback.getStr("nickname");
//        UserAuthorizeEntity authInfo = getAuthInfo(openId, AuthTypeEnum.WECHAT_OPEN);
//        if (authInfo != null) {
//            throw new BaseException("该微信已绑定其他账号");
//        }
//        return saveAuthInfo(userId, openId, nickname, unionId, AuthTypeEnum.WECHAT_OPEN, callback);
//    }
//
//
//    @Override
//    public AuthRequest getAuthRequest() {
//        return authRequest;
//    }
//
//
//    @Async
//    @EventListener
//    public void reloadConfig(EnvConfigRefreshEvent event) {
//        log.debug("微信开放平台授权配置刷新");
//        if (event.getConfig().getEnvKey().equals(ConfigConstants.WECHAT_OPEN_ENV_CONFIG)) {
//            init();
//        }
//    }
//
//
//    @PostConstruct
//    private void init() {
//        try {
//            String value = sysEnvConfigService.getValueByKey(ConfigConstants.WECHAT_OPEN_ENV_CONFIG);
//            AuthConfig authConfig = JsonUtils.jsonToObj(value, AuthConfig.class);
//            if (ObjectUtil.isNull(authConfig)) {
//                return;
//            }
//            // 查询基础域名
//            authRequest = new AuthWeChatOpenRequest(AuthConfig.builder()
//                    .clientId(authConfig.getClientId()).clientSecret(authConfig.getClientSecret())
//                    .redirectUri(getBaseDomain() + "authLogin/wechatOpen").build());
//        } catch (Exception e) {
//            log.error("微信开放平台授权配置初始化失败", e);
//        }
//    }
//}
