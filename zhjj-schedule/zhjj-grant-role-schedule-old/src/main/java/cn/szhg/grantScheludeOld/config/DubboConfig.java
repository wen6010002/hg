package cn.szhg.grantScheludeOld.config;

import cn.szhg.api.notice.service.NoticeFacadeService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Description
 *
 * @author 30597
 * @since 2025-05-08 13:31
 */
@Configuration
public class DubboConfig {

    @DubboReference(version = "1.0.0")
    private NoticeFacadeService noticeFacadeService;
    /**
     * 消息发送
     */
    @Bean
    public NoticeFacadeService noticeFacadeService() {
        return noticeFacadeService;
    }

}
