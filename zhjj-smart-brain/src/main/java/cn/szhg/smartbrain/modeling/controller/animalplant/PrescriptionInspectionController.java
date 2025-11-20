package cn.szhg.smartbrain.modeling.controller.animalplant;


import cn.szhg.api.customsbusiness.dto.animalPlant.AnimalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.animalplant.PrescriptionInspectionRequestDto;
import cn.szhg.smartbrain.modeling.service.PrescriptionInspectionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.PrescriptionInspectionVo;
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
public class PrescriptionInspectionController {

    private final PrescriptionInspectionService prescriptionInspectionService;


    /**
     * 动植检查验时效列表页
     * @return 动植检查验时效分析模型出参
     */
    @PostMapping ("/queryPrescriptionInspection")
    public ResponseEntity<Page<PrescriptionInspectionVo>> queryPrescriptionInspection(Page<PrescriptionInspectionRequestDto> page, @Validated @RequestBody PrescriptionInspectionRequestDto PrescriptionInspectionRequestDto) {
        return ResponseEntity.ok(prescriptionInspectionService.queryPrescriptionInspection(page,PrescriptionInspectionRequestDto));
    }


    /**
     * 动植检查验时效部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getPrescriptionInspectionTop")
    public ResponseEntity<DataTopVo> getPrescriptionInspectionTop() {
        return ResponseEntity.ok(prescriptionInspectionService.getPrescriptionInspectionTop());
    }

    /**
     * 动植检取样送检详情页
     * @return 货运查验统一回参
     */
    @PostMapping ("/queryPrescriptionInspectionDetail")
    public ResponseEntity<List<CheckDetailResponseVo>> queryPrescriptionInspectionDetail(@RequestBody AnimalPlantDetailRequestDto animalPlantDetailRequestDto) {
        return ResponseEntity.ok(prescriptionInspectionService.queryPrescriptionInspectionDetail(animalPlantDetailRequestDto));
    }
}
