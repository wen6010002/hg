package cn.szhg.smartbrain.modeling.controller.check;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.check.FinalClearanceRequestDto;
import cn.szhg.smartbrain.modeling.service.FinalClearanceService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.FinalClearanceVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
@RequiredArgsConstructor
public class FinalClearanceController {


    private final FinalClearanceService finalClearanceService;


    /**
     * 结关放行列表页
     * @return 报告未出结关放行模型出参
     */
    @PostMapping ("/queryFinalClearance")
    public ResponseEntity<Page<FinalClearanceVo>> queryFinalClearance(Page<FinalClearanceRequestDto> page, @Validated @RequestBody FinalClearanceRequestDto FinalClearanceRequestDto) {
        return ResponseEntity.ok(finalClearanceService.queryFinalClearance(page,FinalClearanceRequestDto));
    }


    /**
     * 结关放行顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getFinalClearanceTop")
    public ResponseEntity<DataTopVo> getFinalClearanceTop() {
        return ResponseEntity.ok(finalClearanceService.getFinalClearanceTop());
    }

    /**
     * 结关放行详情页
     * @return 货运查验统一回参
     */
    @PostMapping ("/queryFinalClearanceDetail")
    public ResponseEntity<List<CheckDetailResponseVo>> queryFinalClearanceDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(finalClearanceService.queryFinalClearanceDetail(checkDetailRequestDto));
    }
}
