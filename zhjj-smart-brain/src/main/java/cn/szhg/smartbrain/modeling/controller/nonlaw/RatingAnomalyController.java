package cn.szhg.smartbrain.modeling.controller.nonlaw;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.nonlaw.RatingAnomalyRequestDto;
import cn.szhg.smartbrain.modeling.service.RatingAnomalyService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.RatingAnomalyVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class RatingAnomalyController {

    @Autowired
    private RatingAnomalyService RatingAnomalyService;


    /**
     * 评分异常列表页
     * @return
     */
    @PostMapping ("/queryRatingAnomaly")
    public ResponseEntity<Page<RatingAnomalyVo>> queryRatingAnomaly(Page<RatingAnomalyRequestDto> page, @Validated @RequestBody RatingAnomalyRequestDto RatingAnomalyRequestDto) {
        return ResponseEntity.ok(RatingAnomalyService.queryRatingAnomaly(page,RatingAnomalyRequestDto));
    }


    /**
     * 评分异常顶部数量统计
     * @return
     */
    @GetMapping ("/getRatingAnomalyTop")
    public ResponseEntity<DataTopVo> getRatingAnomalyTop() {
        return ResponseEntity.ok(RatingAnomalyService.getRatingAnomalyTop());
    }
}
