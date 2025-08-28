package cn.szhg.smartbrain.modeling.controller.check;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.check.FinalClearanceRequestDto;
import cn.szhg.smartbrain.modeling.service.FinalClearanceService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.FinalClearanceVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class FinalClearanceController {

    @Autowired
    private FinalClearanceService finalClearanceService;


    /**
     * 结关放行列表页
     * @return
     */
    @PostMapping ("/queryFinalClearance")
    public ResponseEntity<Page<FinalClearanceVo>> queryFinalClearance(Page<FinalClearanceRequestDto> page, @Validated @RequestBody FinalClearanceRequestDto FinalClearanceRequestDto) {
        return ResponseEntity.ok(finalClearanceService.queryFinalClearance(page,FinalClearanceRequestDto));
    }


    /**
     * 结关放行顶部数量统计
     * @return
     */
    @GetMapping ("/getFinalClearanceTop")
    public ResponseEntity<DataTopVo> getFinalClearanceTop() {
        return ResponseEntity.ok(finalClearanceService.getFinalClearanceTop());
    }
}
