package cn.szhg.notice.config;


import cn.szhg.notice.service.NotifyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;

@Configurable
@Slf4j
public class NotifyConfig {
    @Bean
    public NotifyService notifyService() {
        try {
            return new NotifyService(NotifyService.WSDL_LOCATION);
        } catch (Exception e) {
            log.error("Failed to instantiate NotifyService", e);
            throw e;
        }
    }
}
