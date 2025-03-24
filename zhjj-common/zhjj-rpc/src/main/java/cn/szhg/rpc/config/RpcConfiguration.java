package cn.szhg.rpc.config;

import cn.szhg.rpc.facade.FacadeAspect;
import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

/**
 * Rpc 配置
 *
 * @author szdx Hollis
 */
@EnableDubbo(scanBasePackages = "cn.szhg.**.facade")
@Configuration
public class RpcConfiguration {

    @Bean
    public FacadeAspect facadeAspect() {
        return new FacadeAspect();
    }
}
