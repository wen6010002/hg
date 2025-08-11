package cn.szhg.smartbrain.modeling.controller.nonlaw;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.nonlaw.RatingAnomalyRequestDto;
import cn.szhg.smartbrain.modeling.service.RatingAnomalyService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.RatingAnomalyVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
@RequiredArgsConstructor
public class RatingAnomalyController {


    private final RatingAnomalyService ratingAnomalyService;


    /**
     * 评分异常列表页
     * @return 评分异常模型出参
     */
    @PostMapping ("/queryRatingAnomaly")
    public ResponseEntity<Page<RatingAnomalyVo>> queryRatingAnomaly(Page<RatingAnomalyRequestDto> page, @Validated @RequestBody RatingAnomalyRequestDto RatingAnomalyRequestDto) {
        return ResponseEntity.ok(ratingAnomalyService.queryRatingAnomaly(page,RatingAnomalyRequestDto));
    }


    /**
     * 评分异常顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getRatingAnomalyTop")
    public ResponseEntity<DataTopVo> getRatingAnomalyTop() {
        return ResponseEntity.ok(ratingAnomalyService.getRatingAnomalyTop());
    }
}
