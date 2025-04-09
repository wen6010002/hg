//package cn.szhg.tduck.framework.accout_auth.auth;
//
//import cn.hutool.core.util.ObjectUtil;
//import cn.hutool.core.util.StrUtil;
//import cn.hutool.json.JSONObject;
//
//import cn.szhg.tduck.common.constant.ConfigConstants;
//import cn.szhg.tduck.common.exception.BaseException;
//import cn.szhg.tduck.common.util.JsonUtils;
//import cn.szhg.tduck.framework.accout_auth.entity.UserAuthorizeEntity;
//import cn.szhg.tduck.framework.accout_auth.entity.enums.AuthTypeEnum;
//import cn.szhg.tduck.framework.envconfig.entity.event.EnvConfigRefreshEvent;
//import jakarta.annotation.PostConstruct;
//import lombok.extern.slf4j.Slf4j;
//import me.zhyd.oauth.config.AuthConfig;
//import me.zhyd.oauth.model.AuthCallback;
//import me.zhyd.oauth.request.AuthRequest;
//import me.zhyd.oauth.request.AuthWeChatEnterpriseQrcodeRequest;
//import me.zhyd.oauth.utils.AuthStateUtils;
//import org.springframework.context.event.EventListener;
//import org.springframework.scheduling.annotation.Async;
//import org.springframework.stereotype.Component;
//import org.springframework.transaction.annotation.Transactional;
//
///**
// * @author : tduck
// * 企微授权操作
// **/
//@Slf4j
//@Component("wechatEnterpriseAuthOperation")
//public class WeChatEnterpriseAuthOperation extends BaseAuthOperation {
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
//        String uuid = entries.getStr("uuid");
//        String realname = entries.getStr("nickname");
//        // 参考文档 https://justauth.wiki/guide/oauth/wechat_enterprise_qrcode/#_2-4-%E4%BB%A5%E4%B8%8A%E5%AE%8C%E6%95%B4%E4%BB%A3%E7%A0%81%E5%A6%82%E4%B8%8B
//        UserAuthorizeEntity authInfo = getAuthInfo(uuid, AuthTypeEnum.WECHAT_ENTERPRISE);
//        return notRegisterLogin(authInfo, uuid, realname, entries);
//    }
//
//
//    @Override
//    public UserAuthorizeEntity bindAuthInfo(JSONObject callback, String userId) {
//        String uuid = callback.getStr("uuid");
//        String nickname = callback.getStr("nickname");
//        UserAuthorizeEntity authInfo = getAuthInfo(uuid, AuthTypeEnum.WECHAT_ENTERPRISE);
//        if (authInfo != null) {
//            throw new BaseException("该企业微信已绑定其他账号");
//        }
//        return saveAuthInfo(userId, uuid, nickname, StrUtil.EMPTY, AuthTypeEnum.WECHAT_ENTERPRISE, callback);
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
//        log.debug("企微微信配置刷新");
//        if (event.getConfig().getEnvKey().equals(ConfigConstants.WECHAT_ENTERPRISE_ENV_CONFIG)) {
//            init();
//        }
//    }
//
//
//    @PostConstruct
//    private void init() {
//        String value = sysEnvConfigService.getValueByKey(ConfigConstants.WECHAT_ENTERPRISE_ENV_CONFIG);
//        try {
//            AuthConfig authConfig = JsonUtils.jsonToObj(value, AuthConfig.class);
//            if (ObjectUtil.isNull(authConfig)) {
//                return;
//            }
//            authRequest = new AuthWeChatEnterpriseQrcodeRequest(AuthConfig.builder()
//                    .clientId(authConfig.getClientId())
//                    .clientSecret(authConfig.getClientSecret())
//                    .agentId(authConfig.getAgentId())
//                    .redirectUri(getBaseDomain() + "authLogin/wechatEnterprise").build());
//        } catch (Exception e) {
//            log.error("企业微信配置错误", e);
//        }
//    }
//
//}
