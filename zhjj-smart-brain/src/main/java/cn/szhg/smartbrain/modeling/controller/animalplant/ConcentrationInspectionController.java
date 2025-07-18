package cn.szhg.smartbrain.modeling.controller.animalplant;


import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.animalplant.ConcentrationInspectionRequestDto;
import cn.szhg.smartbrain.modeling.service.ConcentrationInspectionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.ConcentrationInspectionVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckCustomInformationVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.GoodsFollowDeptCustomStatisticsVo;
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
public class ConcentrationInspectionController {

    @Autowired
    private ConcentrationInspectionService concentrationInspectionService;


    /**
     * 动植检连续跟科列表页
     * @return
     */
    @PostMapping ("/queryConcentrationInspection")
    public ResponseEntity<Page<ConcentrationInspectionVo>> queryConcentrationInspection(Page<ConcentrationInspectionRequestDto> page, @Validated @RequestBody ConcentrationInspectionRequestDto ConcentrationInspectionRequestDto) {
        return ResponseEntity.ok(concentrationInspectionService.queryConcentrationInspection(page,ConcentrationInspectionRequestDto));
    }


    /**
     * 动植检连续跟科部数量统计
     * @return
     */
    @GetMapping ("/getConcentrationInspectionTop")
    public ResponseEntity<DataTopVo> getConcentrationInspectionTop() {
        return ResponseEntity.ok(concentrationInspectionService.getConcentrationInspectionTop());
    }

    /**
     * 动植检连续跟科详情页
     * @return
     */
    @PostMapping ("/queryConcentrationInspectionDetail")
    public ResponseEntity<List<CheckDetailResponseVo>> queryConcentrationInspectionDetail(@RequestBody animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        return ResponseEntity.ok(concentrationInspectionService.queryConcentrationInspectionDetail(animalPlantDetailRequestDto));
    }


    /**
     * 动植检连续跟科总览页-通关统计
     * @return
     */
    @PostMapping ("/queryConcentrationCustomStatistics")
    public ResponseEntity<List<GoodsFollowDeptCustomStatisticsVo>> queryConcentrationCustomStatistics(@RequestBody animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        return ResponseEntity.ok(concentrationInspectionService.queryConcentrationCustomStatistics(animalPlantDetailRequestDto));
    }


    /**
     * 动植检连续跟科总览页-通关分布散点
     * @return
     */
    @PostMapping ("/queryConcentrationDeptSplashed")
    public ResponseEntity<CheckSplashedVo> queryConcentrationDeptSplashed(@RequestBody animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        return ResponseEntity.ok(concentrationInspectionService.queryConcentrationDeptSplashed(animalPlantDetailRequestDto));
    }


    /**
     * 动植检连续跟科总览页-基础信息统计
     * @return
     */
    @PostMapping ("/queryConcentrationCustomInformation")
    public ResponseEntity<CheckCustomInformationVo> queryConcentrationCustomInformation(@RequestBody  animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        return ResponseEntity.ok(concentrationInspectionService.queryConcentrationCustomInformation(animalPlantDetailRequestDto));
    }
}
