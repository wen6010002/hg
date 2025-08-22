package cn.szhg.profile.featureExtract.controller;

import cn.szhg.profile.featureExtract.domain.entity.InspectionRequest;
import cn.szhg.profile.featureExtract.domain.entity.RiskRequest;
import cn.szhg.profile.featureExtract.service.FeatureExtractService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 特征分析
 *
 * @author jinwuang
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/featureExtract")
public class FeatureExtractController {

    private final FeatureExtractService featureExtractService;

    /**
     * 获取查验数据
     */
    @PostMapping("/getInspectionData")
    public Result<?> getInspectionData(@RequestBody InspectionRequest request) {
       return Result.success(featureExtractService.getInspectionData(request));
    }

    /**
     * 获取审单数据
     */
    @PostMapping("/getExaminationData")
    public Result<?> getExaminationData(@RequestBody InspectionRequest request) {
        return Result.success(featureExtractService.getExaminationData(request));
    }

    /**
     * 获取审像数据
     */
    @PostMapping("/getAuditionData")
    public Result<?> getAuditionData(@RequestBody InspectionRequest request) {
        return Result.success(featureExtractService.getAuditionData(request));
    }

    /**
     * 获取查验能力数据
     */
    @PostMapping("/getInspectionRank")
    public Result<?> getInspectionRank(@RequestBody InspectionRequest request) {
        return Result.success(featureExtractService.getInspectionRank(request));
    }

    /**
     * 获取审单能力数据
     */
    @PostMapping("/getExaminationRank")
    public Result<?> getExaminationRank(@RequestBody InspectionRequest request) {
        return Result.success(featureExtractService.getExaminationRank(request));
    }

    @PostMapping("/getAuditionRank")
    public Result<?> getAuditionRank(@RequestBody InspectionRequest request) {
        return Result.success(featureExtractService.getAuditionRank(request));
    }

    @PostMapping("/getTensorParams")
    public Result<?> getTensorParams(@RequestBody String modelType) {
        return Result.success(featureExtractService.getTensorParams(modelType));
    }

    @PostMapping("/getTensorData")
    public Result<?> getTensorData(@RequestBody RiskRequest request) {
        return Result.success(featureExtractService.getTensorData(request));
    }
}
