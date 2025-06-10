package cn.szhg.smartbrain.modeling.controller.animalplant;


import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.animalplant.ConsistencyInspectionRequestDto;
import cn.szhg.smartbrain.modeling.service.ConsistencyInspectionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.ConsistencyInspectionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class ConsistencyInspectionController {

    @Autowired
    private ConsistencyInspectionService consistencyInspectionService;


    /**
     * 动植检查验能力列表页
     * @return
     */
    @PostMapping ("/queryConsistencyInspection")
    public ResponseEntity<Page<ConsistencyInspectionVo>> queryConsistencyInspection(Page<ConsistencyInspectionRequestDto> page, @Validated @RequestBody ConsistencyInspectionRequestDto ConsistencyInspectionRequestDto) {
        return ResponseEntity.ok(consistencyInspectionService.queryConsistencyInspection(page,ConsistencyInspectionRequestDto));
    }


    /**
     * 动植检查验能力部数量统计
     * @return
     */
    @GetMapping ("/getConsistencyInspectionTop")
    public ResponseEntity<DataTopVo> getConsistencyInspectionTop() {
        return ResponseEntity.ok(consistencyInspectionService.getConsistencyInspectionTop());
    }

    /**
     * 动植检查验能力详情页
     * @return
     */
    @PostMapping ("/queryConsistencyInspectionDetail")
    public ResponseEntity<List<CheckDetailResponseVo>> queryConsistencyInspectionDetail(@RequestBody animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        return ResponseEntity.ok(consistencyInspectionService.queryConsistencyInspectionDetail(animalPlantDetailRequestDto));
    }
}
