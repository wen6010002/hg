package cn.szhg.profile.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * RestTemplate配置类
 * 配置HTTP客户端工具RestTemplate，用于调用外部HTTP接口（如GPT服务等）
 *
 * @author jin
 */
@Configuration
public class RestRestTemplateConfig {

    /**
     * 创建RestTemplate Bean
     * RestTemplate用于发起HTTP请求，调用第三方REST API接口
     *
     * @return RestTemplate实例
     */
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}