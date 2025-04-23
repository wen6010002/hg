package cn.szhg.videoanalysisweb.controller;


import cn.szhg.videoanalysisweb.domain.entity.LegaVideoClipEntity;
import cn.szhg.videoanalysisweb.result.Result;
import cn.szhg.videoanalysisweb.service.LegaVideoClipService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/tduck-api/treasure/slice/tag")
public class LegaVideoSliceTagController {
    private final LegaVideoClipService legaVideoClipService;

    /**
     * 添加标签
     */
    @PostMapping("/addTagByVideo")
    public Result<?> addTag(@RequestBody LegaVideoClipEntity treasureSliceSummaryEntity) {
        return Result.success(legaVideoClipService.updateById(treasureSliceSummaryEntity));
    }



    /**
     * 删除标签
     */
    @PostMapping("/deleteTagByVideo")
    public Result<?> deleteTag(@RequestBody LegaVideoClipEntity treasureSliceSummaryEntity) {
        return Result.success(legaVideoClipService.removeById(treasureSliceSummaryEntity));
    }
}
