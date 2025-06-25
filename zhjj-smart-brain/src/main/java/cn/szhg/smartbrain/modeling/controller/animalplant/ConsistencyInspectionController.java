package cn.szhg.smartbrain.modeling.controller.animalplant;


import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.animalplant.ConsistencyInspectionRequestDto;
import cn.szhg.smartbrain.modeling.service.ConsistencyInspectionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.ConsistencyInspectionVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckCustomInformationVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckStatisticsVo;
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

    /**
     * 动植检查验能力总览页-查验/审批统计
     * @return
     */
    @PostMapping ("/queryConsistencyStatistics")
    public ResponseEntity<List<CheckStatisticsVo>> queryConsistencyStatistics(@RequestBody animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        return ResponseEntity.ok(consistencyInspectionService.queryConsistencyStatistics(animalPlantDetailRequestDto));
    }


    /**
     *  动植检查验能力总览页-查验分布散点
     * @return
     */
    @PostMapping ("/queryConsistencySplashed")
    public ResponseEntity<CheckSplashedVo> queryConsistencySplashed(@RequestBody animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        return ResponseEntity.ok(consistencyInspectionService.queryConsistencySplashed(animalPlantDetailRequestDto));
    }


    /**
     * 动植检查验能力总览页-基础信息统计
     * @return
     */
    @PostMapping ("/queryConsistencyCustomInformation")
    public ResponseEntity<CheckCustomInformationVo> queryConsistencyCustomInformation(@RequestBody animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        return ResponseEntity.ok(consistencyInspectionService.queryConsistencyCustomInformation(animalPlantDetailRequestDto));
    }
}
