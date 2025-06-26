package cn.szhg.tduck.config;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.tduck.common.constant.CommonConstants;
import cn.szhg.tduck.handle.LicenseInterceptor;
import cn.szhg.tduck.storage.cloud.OssStorageConfig;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.storage.enums.OssTypeEnum;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.Collections;
import java.util.List;

/**
 * web mvc 配置
 * WebMvcConfigurer 是一个接口，用于配置全局的SpringMVC的相关属性，采用JAVABean的方式来代替传统的XML配置文件，提供了跨域设置、静态资源处理器、类型转化器、自定义拦截器、页面跳转等能力。
 *
 * @author smalljop
 */
@Configuration
@RequiredArgsConstructor
public class WebMvcConfig implements WebMvcConfigurer {

    /**
     * html静态资源   js静态资源    css静态资源
     */
    private final List<String> staticResources = CollUtil.newArrayList(
            "/login",
            "/authLoginByRedisToken",
            "/register",
            "/treasure/license/**",
            "/treasure/process/**",
            //"/treasure/account/**", /*FIXME：本地测试用的！*/
            "/**/*.html",
            "/**/*.js",
            "/**/*.css",
            "/**/*.woff",
            "/**/*.ttf");

    private final LicenseInterceptor licenseInterceptor;

    /**
     * 配置本地文件上传的虚拟路径和静态化的文件生成路径
     * 备注：这是一种图片上传访问图片的方法，推荐使用nginx反向代理访问图片
     *
     * @param registry 静态资源映射
     */
    @Override
    public void addResourceHandlers(@NotNull ResourceHandlerRegistry registry) {
        OssStorageConfig config = OssStorageFactory.getConfig();
        if (ObjectUtil.isNotNull(config) && OssStorageFactory.getConfig().getOssType() == OssTypeEnum.LOCAL) {
            // 文件上传
            String uploadFolder = config.getUploadFolder();
            System.out.println("xxxxxxxxxxxxxxxxxxxxxx");
            System.out.println(uploadFolder);
            uploadFolder = StringUtils.appendIfMissing(uploadFolder, CommonConstants.URL_SEPARATOR);
            registry.addResourceHandler(config.getAccessPathPattern())
                    .addResourceLocations("file:" + uploadFolder);
        }
        //这句不要忘了，否则项目默认静态资源映射会失效
        registry.addResourceHandler("swagger-ui.html").addResourceLocations("classpath:/META-INF/resources/");
        // swagger 配置
        registry.addResourceHandler("doc.html").addResourceLocations("classpath:/META-INF/resources/");
        registry.addResourceHandler("/webjars/**").addResourceLocations("classpath:/META-INF/resources/webjars/");
        registry.addResourceHandler("/**").addResourceLocations("classpath:/static/");

    }

    /**
     * 增加拦截器
     *
     * @param registry 拦截器
     */
    @Override
    public void addInterceptors(@NotNull InterceptorRegistry registry) {
//        registry.addInterceptor(licenseInterceptor).addPathPatterns("/**").excludePathPatterns(staticResources);
    }

    /**
     * 跨域配置
     */
    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        // SpringBoot2.4.0 [allowedOriginPatterns]代替[allowedOrigins]
        config.setAllowedOriginPatterns(Collections.singletonList("*"));
        // 设置访问源请求头
        config.addAllowedHeader(CorsConfiguration.ALL);
        // 设置访问源请求方法
        config.addAllowedMethod(CorsConfiguration.ALL);
        // 对接口配置跨域设置
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}
