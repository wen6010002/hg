package cn.szhg.notice.config;


import cn.szhg.notice.service.NotifyService;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;

@Configurable
public class NotifyConfig {

    @Bean
    public NotifyService notifyService(){
        NotifyService notifyService = new NotifyService(NotifyService.WSDL_LOCATION);
        return  notifyService;
    }
}
