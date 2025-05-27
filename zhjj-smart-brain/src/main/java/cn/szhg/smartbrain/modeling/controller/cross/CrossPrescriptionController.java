package cn.szhg.smartbrain.modeling.controller.cross;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.cross.CrossPrescriptionRequestDto;
import cn.szhg.smartbrain.modeling.service.CrossPrescriptionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.cross.CrossPrescriptionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class CrossPrescriptionController {

    @Autowired
    private CrossPrescriptionService crossPrescriptionService;


    /**
     * 电商查验时效列表页
     * @return
     */
    @PostMapping ("/queryCrossPrescription")
    public ResponseEntity<Page<CrossPrescriptionVo>> queryCrossPrescription(Page<CrossPrescriptionRequestDto> page, @Validated @RequestBody CrossPrescriptionRequestDto CrossPrescriptionRequestDto) {
        return ResponseEntity.ok(crossPrescriptionService.queryCrossPrescription(page,CrossPrescriptionRequestDto));
    }


    /**
     * 电商查验时效顶部数量统计
     * @return
     */
    @GetMapping ("/getCrossPrescriptionTop")
    public ResponseEntity<DataTopVo> getCrossPrescriptionTop() {
        return ResponseEntity.ok(crossPrescriptionService.getCrossPrescriptionTop());
    }
}
