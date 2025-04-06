package cn.szhg.notice.config;


import cn.szhg.notice.service.H4AService.MsgService;
import cn.szhg.notice.service.H4AService.NotifyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class NotifyConfig {
    @Bean
    public NotifyService notifyService() {
        return new NotifyService(NotifyService.WSDL_LOCATION);
    }


    @Bean
    public MsgService msgService() {
        return new MsgService(MsgService.WSDL_LOCATION);
    }
}
