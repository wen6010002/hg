//package cn.szhg.mastersync.controller;
//
//import cn.szhg.mastersync.domain.service.DataSyncService;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
///**
// * Description
// *
// * @author 30597
// * @since 2025-02-06 14:32
// */
//@Slf4j
//@RestController
//@RequestMapping("/test")
//public class TestController {
//    @Autowired
//    private DataSyncService dataSyncService;
//
//    @GetMapping("/sync")
//    public String test(){
//        dataSyncService.syncAllOldUserInfo();
//        return "";
//    }
//
//}
