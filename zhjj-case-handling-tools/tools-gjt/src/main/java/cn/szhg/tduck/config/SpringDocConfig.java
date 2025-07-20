//package cn.szhg.tduck.config;
//
//import cn.hutool.core.util.StrUtil;
//
//import cn.szhg.tduck.common.constant.CommonConstants;
//import io.swagger.v3.oas.models.Components;
//import io.swagger.v3.oas.models.ExternalDocumentation;
//import io.swagger.v3.oas.models.OpenAPI;
//import io.swagger.v3.oas.models.Paths;
//import io.swagger.v3.oas.models.info.Info;
//import io.swagger.v3.oas.models.security.SecurityRequirement;
//import io.swagger.v3.oas.models.security.SecurityScheme;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springdoc.core.SpringDocConfiguration;
//import org.springdoc.core.customizers.OpenApiCustomiser;
//import org.springframework.boot.ApplicationArguments;
//import org.springframework.boot.ApplicationRunner;
//import org.springframework.boot.autoconfigure.AutoConfigureBefore;
//import org.springframework.boot.autoconfigure.web.ServerProperties;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//
///**
// * Swagger 文档配置
// * http://localhost:9101/tduck-api/doc.html#/home
// *
// * @author Lion Li
// */
//@RequiredArgsConstructor
//@Configuration
//@AutoConfigureBefore(SpringDocConfiguration.class)
//@Slf4j
//public class SpringDocConfig implements ApplicationRunner {
//
//    private final ServerProperties serverProperties;
//
//    private static final String SECURITY_SCHEME_NAME = "Authorization";
//
//    @Bean
//    public OpenAPI openApi() {
//        return new OpenAPI().info(new Info().title("项目接口说明文档").description("项目接口说明文档").version("v1.0.0"))
//                .externalDocs(new ExternalDocumentation().description("项目接口说明文档").url("http://localhost:9601/tduck-api/doc.html#/home"))
//                .addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME))
//                .components(new Components().addSecuritySchemes(SECURITY_SCHEME_NAME, new SecurityScheme().name(SECURITY_SCHEME_NAME).type(SecurityScheme.Type.HTTP)
//                        .scheme("Bearer").bearerFormat("JWT")));
//    }
//
//
//    /**
//     * 对已经生成好的 OpenApi 进行自定义操作
//     */
//    @Bean
//    public OpenApiCustomiser openApiCustomiser() {
//        String contextPath = serverProperties.getServlet().getContextPath();
//        String finalContextPath;
//        if (StrUtil.isBlank(contextPath) || CommonConstants.URL_SEPARATOR.equals(contextPath)) {
//            finalContextPath = "";
//        } else {
//            finalContextPath = contextPath;
//        }
//        // 对所有路径增加前置上下文路径
//        return openApi -> {
//            Paths oldPaths = openApi.getPaths();
//            if (oldPaths instanceof PlusPaths) {
//                return;
//            }
//            PlusPaths newPaths = new PlusPaths();
//            oldPaths.forEach((k, v) -> newPaths.addPathItem(finalContextPath + k, v));
//            openApi.setPaths(newPaths);
//        };
//    }
//
//    /**
//     * 单独使用一个类便于判断 解决springDoc路径拼接重复问题
//     *
//     * @author Lion Li
//     */
//    static class PlusPaths extends Paths {
//
//        public PlusPaths() {
//            super();
//        }
//    }
//
//    @Override
//    public void run(ApplicationArguments args) throws Exception {
//        String contextPath = serverProperties.getServlet().getContextPath();
//        Integer serverport=serverProperties.getPort();
//        System.out.println("API Document:http://127.0.0.1:"+serverport+contextPath+"/doc.html");
//    }
//}
