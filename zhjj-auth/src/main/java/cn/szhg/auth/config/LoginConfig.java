package cn.szhg.auth.config;

import cn.gov.customs.casp.sdk.h4a.sso.passport.LogOff;
import cn.gov.customs.casp.sdk.h4a.sso.passport.PassportFilter;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 三通一登录配置
 *
 * @author 30597
 * @since 2025-03-10 10:30
 */
@Configuration
public class LoginConfig {

    @Bean
    public FilterRegistrationBean<PassportFilter> loggingFilter() {
        FilterRegistrationBean<PassportFilter> registrationBean = new FilterRegistrationBean<>();

        registrationBean.setFilter(new PassportFilter());
        registrationBean.addUrlPatterns("/auth/getCustomsCode"); // 指定拦截的路径模式
        registrationBean.setOrder(1); // 设置过滤器的顺序

        return registrationBean;
    }

    @Bean
    public ServletRegistrationBean<LogOff> logOffServlet() {
        ServletRegistrationBean<LogOff> registrationBean = new ServletRegistrationBean<>(new LogOff(), "/LogOff");
        registrationBean.setName("LogOff"); // 设置servlet名称
        return registrationBean;
    }



}
