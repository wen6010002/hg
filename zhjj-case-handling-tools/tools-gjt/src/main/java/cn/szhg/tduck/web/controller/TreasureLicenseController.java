//package cn.szhg.tduck.web.controller;
//
//
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.treasure.vo.LicenseVO;
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
///**
// * TreasureLicenseController 授权证书管理模块
// *
// * @author WuChaoRun
// * @createTime 2024/4/7 14:07:08
// */
//@Tag(name = "关纪通-授权证书管理模块")
//@RequiredArgsConstructor
//@RestController
//@RequestMapping("/treasure/license")
//public class TreasureLicenseController {
//
////    @Resource
////    private LicenseHandler licenseHandler;
//
////    /**
////     * 生成授权证书的授权码
////     *
////     * @param vo 代码
////     */
////    @Operation(summary = "授权证书管理模块-生成授权证书的授权码")
////    @PostMapping("/generate")
////    public Result<?> generateLicense(@RequestBody LicenseVO vo) {
////        return Result.success(licenseHandler.generateLicense(vo.getCode()));
////    }
//
////    /**
////     * 获取授权证书数据
////     *
////     * @param vo 代码
////     */
////    @Operation(summary = "授权证书管理模块-获取授权证书数据")
////    @PostMapping("/auth")
////    public Result<?> authLicense(@RequestBody LicenseVO vo) {
////        return Result.success(licenseHandler.authLicense(vo.getCode()));
////    }
//
//}
