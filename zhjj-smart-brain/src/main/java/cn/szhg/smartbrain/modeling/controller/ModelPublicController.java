package cn.szhg.smartbrain.modeling.controller;

import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.HandlingCluesRequestDto;
import cn.szhg.smartbrain.modeling.dto.OperateRecordRequestDto;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
import cn.szhg.smartbrain.modeling.vo.OperateRecordVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 模型公共模块
 */
@RequestMapping("ModelAnalysis")
@RestController
public class ModelPublicController {

    @Autowired
    private ModelPublicService modelPublicService;

    /**
     * 线索处理查看历史记录
     * @return
     */
    @PostMapping("/getHistoryResult")
    public ResponseEntity<ResponseEntity<List<OperateRecordVo>>> getHistoryResult(@RequestBody OperateRecordRequestDto operateRecordRequestDto) {
        return ResponseEntity.ok(modelPublicService.getHistoryResult(operateRecordRequestDto));
    }

    /**
     * 线索处理
     * 0  已处理
     * 1  未处理
     * 2  了结
     * 3  转核实
     * 4  重点关注
     * 5  暂存
     * @return
     */
    @PostMapping("/HandlingClues")
    public ResponseEntity<Boolean> HandlingClues(@RequestBody HandlingCluesRequestDto handlingCluesRequestDto) {
        return ResponseEntity.ok(modelPublicService.HandlingClues(handlingCluesRequestDto));
    }

    @GetMapping("/test")
    public ResponseEntity<String> test(@RequestParam String num) {
        return ResponseEntity.ok(modelPublicService.test(num));
    }
}
