package cn.szhg.smartbrain.modeling.controller.animalplant;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.animalplant.PrescriptionInspectionRequestDto;
import cn.szhg.smartbrain.modeling.service.PrescriptionInspectionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.PrescriptionInspectionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class PrescriptionInspectionController {

    @Autowired
    private PrescriptionInspectionService prescriptionInspectionService;


    /**
     * 动植检查验时效列表页
     * @return
     */
    @PostMapping ("/queryPrescriptionInspection")
    public ResponseEntity<Page<PrescriptionInspectionVo>> queryPrescriptionInspection(Page<PrescriptionInspectionRequestDto> page, @Validated @RequestBody PrescriptionInspectionRequestDto PrescriptionInspectionRequestDto) {
        return ResponseEntity.ok(prescriptionInspectionService.queryPrescriptionInspection(page,PrescriptionInspectionRequestDto));
    }


    /**
     * 动植检查验时效部数量统计
     * @return
     */
    @GetMapping ("/getPrescriptionInspectionTop")
    public ResponseEntity<DataTopVo> getPrescriptionInspectionTop() {
        return ResponseEntity.ok(prescriptionInspectionService.getPrescriptionInspectionTop());
    }
}
