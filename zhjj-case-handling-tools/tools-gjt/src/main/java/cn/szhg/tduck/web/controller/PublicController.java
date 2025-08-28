//package cn.szhg.tduck.web.controller;
//
//
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.framework.envconfig.service.SysEnvConfigService;
//import cn.szhg.tduck.system.service.ConfigCacheService;
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import jakarta.annotation.security.PermitAll;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import static cn.szhg.tduck.common.constant.ConfigConstants.SYSTEM_INFO_CONFIG;
//
//
///**
// * 公开接口
// *
// * @author tduck
// */
//@Tag(name = "公开接口模块")
//@RestController
//@RequestMapping("/public/")
//public class PublicController {
//
//    @Autowired
//    private SysEnvConfigService configService;
//
//    /*@Autowired
//    private ConfigCacheService configCacheService;*/
//
//    /***
//     * 获取系统信息配置
//     * @return 系统信息配置
//     */
//    @Operation(summary = "获取系统信息配置")
//    @GetMapping("systemInfoConfig")
//    @PermitAll
//    public Result<String> getSystemInfoConfig() {
//        return Result.success(configService.getValueByKey(SYSTEM_INFO_CONFIG));
//    }
//
//    /**
//     * 测试接口
//     */
//    @PostMapping("/test")
//    @Operation(summary = "测试接口")
//    @PermitAll
//    public Result<String> testApi() {
//        return Result.success("测试接口，后端项目运行正常！");
//    }
//
//
//}
