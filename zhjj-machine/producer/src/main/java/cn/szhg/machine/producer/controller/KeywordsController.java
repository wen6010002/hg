package cn.szhg.machine.producer.controller;

import cn.szhg.machine.producer.domain.entity.Keyword;
import cn.szhg.machine.producer.domain.request.PageQueryRequest;
import cn.szhg.machine.producer.service.KeywordsService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 关键字接口
 *
 * @author szdx claude
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/keywords")
public class KeywordsController {

    private final KeywordsService keywordsService;

    /**
     * 从MySQL数据库根据类型查询关键字
     * 返回包含type和keywords字段的对象给Python程序
     */
    @GetMapping("/page")
    public Result<?> getKeywordsByType(PageQueryRequest request) {
        return Result.success(keywordsService.getPage(request));
    }


    /**
     * 更新关键词
     * @param type 关键词类型 (cheat, country, remarks)
     * @param keyword 关键词内容
     * @return 更新结果
     */
    @GetMapping("/add")
    public Result<String> insertKeyword(@RequestParam("type") String type,
                                        @RequestParam("keywords") String keyword,
                                        @RequestParam("describes") String describe
    ) {
        return Result.success(keywordsService.addKeywordsByType(keyword, type,describe));
    }


    /**
     * 删除关键词
     * @param id 主键
     * @return 更新结果
     */
    @GetMapping("/del")
    public Result<String> delKeyword(@RequestParam("id") String id
    ) {
        return Result.success(keywordsService.delKeywords(id));
    }



    /**
     * 修改关键词
     * @param keyword 关键字对象
     * @return 更新结果
     */
    @GetMapping("/update")
    public Result<String> updateKeyword(Keyword keyword) {
        return Result.success(keywordsService.updateKeywords(keyword));
    }



    /**
     * 查询企业信用
     * @param name 企业名称
     * @return 信用等级
     */
    @PostMapping("/credit/trade")
    public Result<Integer> getCreditTrade(@RequestParam("name") String name) {
        log.info("查询经营企业信用: {}", name);
        return Result.success(keywordsService.getCreditTrade(name));
    }


    /**
     * 查询企业信用
     * @param name 企业名称
     * @return 信用等级
     */
    @PostMapping("/credit/agent")
    public Result<Integer> getCreditAgent(@RequestParam("name") String name) {
        log.info("查询申报企业信用: {}", name);
        return Result.success(keywordsService.getCreditAgent(name));
    }




}
