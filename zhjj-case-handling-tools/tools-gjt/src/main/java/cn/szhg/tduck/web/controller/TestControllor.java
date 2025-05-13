//package cn.szhg.tduck.web.controller;
//
//import cn.szhg.tduck.common.util.Result;
//import jakarta.annotation.security.PermitAll;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequiredArgsConstructor
//public class TestControllor {
//
//    @PermitAll
//    @GetMapping("/test")
//    public Result test() {
//        System.out.println("测试接口被调用");
//        return Result.success("test","测试成功");
//    }
//}
