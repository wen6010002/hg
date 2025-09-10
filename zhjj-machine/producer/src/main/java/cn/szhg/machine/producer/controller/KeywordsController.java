package cn.szhg.machine.producer.controller;


import cn.szhg.machine.producer.service.KeywordsService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

/**
 * 关键字接口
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
    public Result<Boolean> addKeywords(@RequestParam("keywords") String keywords, @RequestParam("type")String type) {
        return Result.success(keywordsService.addKeywords(keywords)) ;
    }


    @GetMapping("/del")
    public Result<Boolean> delKeywords(@RequestParam("keywords") String keywords, @RequestParam("type")String type) {
        return Result.success(keywordsService.delKeywords(keywords)) ;
    }

    @GetMapping("/list")
    public Result<Set<String>> getKeywords(@RequestParam("type")String type) {
        return Result.success(keywordsService.getKeywords());
    }


}
