package cn.szhg.smartbrain.modeling.controller.animalplant;


import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.animalplant.SamplingInspectionRequestDto;
import cn.szhg.smartbrain.modeling.service.SamplingInspectionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.SamplingInspectionVo;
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
public class SamplingInspectionController {

    @Autowired
    private SamplingInspectionService samplingInspectionService;


    /**
     * 动植检取样送检列表页
     * @return
     */
    @PostMapping ("/querySamplingInspection")
    public ResponseEntity<Page<SamplingInspectionVo>> querySamplingInspection(Page<SamplingInspectionRequestDto> page, @Validated @RequestBody SamplingInspectionRequestDto SamplingInspectionRequestDto) {
        return ResponseEntity.ok(samplingInspectionService.querySamplingInspection(page,SamplingInspectionRequestDto));
    }


    /**
     * 动植检取样送检部数量统计
     * @return
     */
    @GetMapping ("/getSamplingInspectionTop")
    public ResponseEntity<DataTopVo> getSamplingInspectionTop() {
        return ResponseEntity.ok(samplingInspectionService.getSamplingInspectionTop());
    }


    /**
     * 动植检取样送检详情页
     * @return
     */
    @PostMapping ("/querySamplingInspectionDetail")
    public ResponseEntity<List<CheckDetailResponseVo>> querySamplingInspectionDetail(@RequestBody animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        return ResponseEntity.ok(samplingInspectionService.querySamplingInspectionDetail(animalPlantDetailRequestDto));
    }
}
