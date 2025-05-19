package cn.szhg.machine.producer.controller;


import cn.szhg.machine.producer.service.KeywordsService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

/**
 * 认证相关接口
 *
 * @author szdx Hollis
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/keywords")
public class KeywordsController {


    private final KeywordsService keywordsService;

    @GetMapping("/add")
    public Result<Boolean> addKeywords(String keywords) {
        return Result.success(keywordsService.addKeywords(keywords)) ;
    }


    @GetMapping("/del")
    public Result<Boolean> delKeywords(String keywords) {
        return Result.success(keywordsService.delKeywords(keywords)) ;
    }

    @GetMapping("/get")
    public Result<Set<String>> getKeywords() {
        return Result.success(keywordsService.getKeywords());
    }


}
