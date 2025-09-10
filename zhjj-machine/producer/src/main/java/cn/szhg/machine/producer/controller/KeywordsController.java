package cn.szhg.machine.producer.controller;

import cn.szhg.machine.producer.domain.entity.KeywordDTO;
import cn.szhg.machine.producer.service.KeywordsService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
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
        return Result.success(keywordsService.addKeywordsByType(keywords, type)) ;
    }


    @GetMapping("/del")
    public Result<Boolean> delKeywords(@RequestParam("keywords") String keywords, @RequestParam("type")String type) {
        return Result.success(keywordsService.delKeywordsByType(keywords, type)) ;
    }

    @GetMapping("/list")
    public Result<Set<String>> getKeywords(@RequestParam("type")String type) {
        return Result.success(keywordsService.getKeywords());
    }

    @GetMapping("/listByType")
    public Result<Set<String>> getKeywordsByType(@RequestParam("type")String type) {
        return Result.success(keywordsService.getKeywordsByType(type));
    }

    /**
     * 从MySQL数据库根据类型查询关键字
     * 返回包含type和keywords字段的对象给Python程序
     */
    @GetMapping("/listByTypeFromDB")
    public Result<KeywordDTO> getKeywordsDTOByType(@RequestParam("type")String type) {
        log.info("从数据库查询关键字请求: type={}", type);
        KeywordDTO result = keywordsService.getKeywordsDTOByType(type);
        return Result.success(result);
    }

    /**
     * 获取所有类型的关键字
     * 返回包含type和keywords字段的对象列表给Python程序
     */
    @GetMapping("/get")
    public Result<List<KeywordDTO>> getKeywords() {
        log.info("查询所有关键字请求");
        List<KeywordDTO> result = keywordsService.getAllKeywordsDTO();
        return Result.success(result);
    }

    /**
     * 更新关键词
     * @param type 关键词类型 (cheat, country, remarks)
     * @param keyword 关键词内容
     * @return 更新结果
     */
    @PostMapping("/add")
    public Result<Boolean> insertKeyword(@RequestParam("type") String type, 
                                        @RequestParam("keyword") String keyword) {
        log.info("更新关键词请求: type={}, keyword={}", type, keyword);
        Boolean result = keywordsService.addKeywordsByType(keyword, type);
        return Result.success(result);
    }


}
