package cn.szhg.tduck.config;


import cn.szhg.tduck.web.filter.HttpTraceLogFilter;
import cn.szhg.tduck.web.filter.ValidateCodeFilter;
import jakarta.servlet.DispatcherType;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 过滤器配置
 *
 * @author smalljop
 * @description 过滤器配置
 * @create 2019-01-29 16:27
 **/
@Configuration
@RequiredArgsConstructor
public class FilterConfig {

    /**
     * 过滤的内容路径
     */
    @Setter
    @Value("${server.servlet.context-path}")
    private String contextPath;

    /**
     * 请求日志 过滤器
     * 是否开启该过滤器需要在配置文件application.yml中 配置 platform.request.trace-log=true
     * @return FilterRegistrationBean 自定义注册过滤器
     */
    @Bean
    @ConditionalOnProperty(prefix = "platform.request", name = "trace-log", havingValue = "true")
    public FilterRegistrationBean<?> httpTraceLogFilterRegistration() {
        FilterRegistrationBean<HttpTraceLogFilter> registration = new FilterRegistrationBean<>();
        registration.setDispatcherTypes(DispatcherType.REQUEST);
        registration.setFilter(new HttpTraceLogFilter());
//        registration.addUrlPatterns("/*");
        registration.setName("httpTraceLogFilter");
        registration.setOrder(Integer.MAX_VALUE - 2);
        return registration;
    }

    /**
     * 验证码过滤器
     * 是否开启该过滤器需要在配置文件application.yml中 配置 aj.captcha.enable=true
     *
     * @return FilterRegistrationBean 自定义注册过滤器
     */
    @Bean
    @ConditionalOnProperty(prefix = "aj.captcha", name = "enable", havingValue = "true", matchIfMissing = true)
    public FilterRegistrationBean<?> validateCodeFilterRegistration() {
        FilterRegistrationBean<ValidateCodeFilter> registration = new FilterRegistrationBean<>();
        registration.setDispatcherTypes(DispatcherType.REQUEST);
        ValidateCodeFilter validateCodeFilter = new ValidateCodeFilter();
        validateCodeFilter.setContextPath(contextPath);
        registration.setFilter(validateCodeFilter);
        registration.addUrlPatterns("/*");
        registration.setName("validateCodeFilter");
        registration.setOrder(Integer.MAX_VALUE - 1);
        return registration;
    }

}