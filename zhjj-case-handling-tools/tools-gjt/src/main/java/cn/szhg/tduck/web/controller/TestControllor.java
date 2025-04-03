package cn.szhg.tduck.web.controller;

import cn.szhg.tduck.common.util.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping()
public class TestControllor {
    @GetMapping("/getInfo")
    public Result test() {
        return Result.success("test");
    }
}
