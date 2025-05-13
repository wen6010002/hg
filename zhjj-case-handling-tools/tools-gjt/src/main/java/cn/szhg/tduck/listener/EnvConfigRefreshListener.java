package cn.szhg.tduck.listener;



import cn.szhg.tduck.common.constant.ConfigConstants;
import cn.szhg.tduck.common.util.JsonUtils;
import cn.szhg.tduck.framework.envconfig.entity.event.EnvConfigRefreshEvent;


import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
//import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

/**
 * 系统配置更新监听器
 *
 * @author : tduck
 * @description :  系统配置更新
 * @create :  2021/11/30 10:40
 **/
@Component
@RequiredArgsConstructor
@Slf4j
public class EnvConfigRefreshListener {

    private final StringRedisTemplate redisTemplate;



    /**
     * 更新系统环境配置
     *
     * @param event 环境配置更新事件
     */
    @EventListener
    public void envConfigRefreshEvent(EnvConfigRefreshEvent event) {
        log.debug("配置更新:{}", JsonUtils.objToJson(event.getConfig()));
        switch (event.getConfig().getEnvKey().trim()) {
            case ConfigConstants.FILE_ENV_CONFIG:
                OssStorageFactory.build();
                break;
//            case ConfigConstants.SMS_ENV_CONFIG:
//                SmsConfiguration.buildMsgSender();
//                break;
//            case ConfigConstants.EMAIL_ENV_CONFIG:
//                MailConfiguration.buildMailSender();
//                break;
//            case ConfigConstants.WX_MP_ENV_CONFIG:
//                WxMpProperties.MpConfig mpConfig = JsonUtils.jsonToObj(JsonUtils.objToJson(event.getConfig().getEnvValue()), WxMpProperties.MpConfig.class);
//                WxMpServiceImpl wxService = SpringContextUtils.getBean(WxMpServiceImpl.class);
//                WxMpConfiguration.setWxMpConfig(wxService, mpConfig, redisTemplate);
//                break;
//            case ConfigConstants.WX_PAY_ENV_CONFIG:
//                WxPayProperties properties = JsonUtils.jsonToObj(JsonUtils.objToJson(event.getConfig().getEnvValue()), WxPayProperties.class);
//                WxPayService wxPayService = SpringContextUtils.getBean(WxPayService.class);
//                Optional.ofNullable(properties).ifPresent(p -> WxPayConfiguration.setPayConfig(wxPayService, p));
//                break;
            default:
                break;
        }

    }


}
