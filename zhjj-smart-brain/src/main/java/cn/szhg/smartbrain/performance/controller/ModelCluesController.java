package cn.szhg.smartbrain.performance.controller;


import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.performance.dto.ModelCluesDto;
import cn.szhg.smartbrain.performance.service.ModelCluesService;
import cn.szhg.smartbrain.performance.vo.ModelCluesVO;
import cn.szhg.smartbrain.performance.vo.ModelWorkVO;
import cn.szhg.smartbrain.performance.vo.OperateRecordVo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 模型绩效数据
 */
@RequestMapping("ModelPerformance")
@RestController
@RequiredArgsConstructor
public class ModelCluesController {

    private final ModelCluesService modelCluesService;

    /**
     * 获取模型运行数据
     * @return Description
     */
    @PostMapping("/getWorkingData")
    @SaCheckLogin
    public ResponseEntity<List<ModelWorkVO>> getWorkingData(ModelCluesDto modelCluesDto) {
        return ResponseEntity.ok(modelCluesService.getWorkingData(modelCluesDto));
    }


    /**
     * 获取模型线索数据
     * @return Description
     */// TODO: 2025/9/18 需要添加关区数据权限
    @PostMapping("/getModelCluesData")
    @SaCheckLogin
    public ResponseEntity<List<ModelCluesVO>> getModelCluesData(ModelCluesDto modelCluesDto) {
        return ResponseEntity.ok(modelCluesService.getModelCluesData(modelCluesDto));
    }


    /**
     * 获取个人办结情况
     * @return 个人办结情况
     */
    @PostMapping("/getPersonalInformation")
    @SaCheckLogin
    public ResponseEntity<List<OperateRecordVo>> getPersonalInformation() {
        return ResponseEntity.ok(modelCluesService.getPersonalInformation());
    }



}