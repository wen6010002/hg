//package cn.szhg.tduck.handle;
//
//import cn.hutool.core.util.StrUtil;
//
//import cn.szhg.tduck.common.constant.ResponseCodeConstants;
//import cn.szhg.tduck.common.util.ResponseUtils;
//import cn.szhg.tduck.common.util.Result;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.jetbrains.annotations.NotNull;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//import org.springframework.web.servlet.HandlerInterceptor;
//import org.springframework.web.servlet.ModelAndView;
//
///**
// * 证书拦截器
// * @author LiGezZ
// */
//@Component
//@RequiredArgsConstructor
//@Slf4j
//public class LicenseInterceptor implements HandlerInterceptor {
//
//    private final LicenseHandler licenseHandler;
//
//    @Value("${license.enabled: true}")
//    private Boolean licenseEnabled;
//
//    @Override
//    public boolean preHandle(HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull Object handler) {
//         String servletPath = request.getServletPath();
//        //System.out.println("进入LicenseInterceptor拦截器,URL:"+servletPath);
//        if (!licenseEnabled) {
//            return true;
//        }
//
//
//
//        // 查看是否授权成功
//        boolean license = licenseHandler.loadLicense();
//        if (!license) {
//            log.info("LicenseInterceptor 系统暂未授权");
//            String msg = StrUtil.format("请求访问：{}，LicenseInterceptor无法访问系统资源", request.getRequestURI());
//            ResponseUtils.outHttpJson(response, Result.failed(ResponseCodeConstants.INVALID_LICENSE, msg));
//        }
//        System.out.println("---------------------放行----------------------------------");
//        return true;
//    }
//
//
//   /* @Override
//    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
//        return HandlerInterceptor.super.preHandle(request, response, handler);
//    }
//*/
//    @Override
//    public void postHandle(@NotNull HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull Object handler, ModelAndView modelAndView) {
//
//    }
//
//    @Override
//    public void afterCompletion(@NotNull HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull Object handler, Exception ex) {
//
//    }
//}
