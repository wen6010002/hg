package cn.szhg.smartbrain.performance.controller;


import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.performance.dto.ModelCluesDto;
import cn.szhg.smartbrain.performance.dto.NotificationDto;
import cn.szhg.smartbrain.performance.service.ModelCluesService;
import cn.szhg.smartbrain.performance.vo.ModelCluesVO;
import cn.szhg.smartbrain.performance.vo.ModelWorkVO;
import cn.szhg.smartbrain.performance.vo.OperateRecordVo;
import cn.szhg.smartbrain.performance.vo.PersonalCluesVo;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<List<ModelWorkVO>> getWorkingData(@RequestBody ModelCluesDto modelCluesDto) {
        return ResponseEntity.ok(modelCluesService.getWorkingData(modelCluesDto));
    }


    /**
     * 获取模型线索数据
     * @return Description
     */
    @PostMapping("/getModelCluesData")
    @SaCheckLogin
    public ResponseEntity<List<ModelCluesVO>> getModelCluesData(@RequestBody ModelCluesDto modelCluesDto) {
        return ResponseEntity.ok(modelCluesService.getModelCluesData(modelCluesDto));
    }


    /**
     * 获取个人办结情况
     * @return 个人办结情况
     */// TODO: 2025/9/24 可能需要添加所在关区的办结情况，出个比例
    @GetMapping("/getPersonalCompleteInfo")
    @SaCheckLogin
    public ResponseEntity<List<OperateRecordVo>> getPersonalCompleteInfo() {
        return ResponseEntity.ok(modelCluesService.getPersonalCompleteInfo());
    }


    /**
     * 获取个人所属关区涉及线索情况
     * @return 线索情况
     */
    @PostMapping("/getPersonalCluesInfo")
    @SaCheckLogin
    public ResponseEntity<List<PersonalCluesVo>> getPersonalCluesInfo(@RequestBody ModelCluesDto modelCluesDto) {
        return ResponseEntity.ok(modelCluesService.getPersonalCluesInfo(modelCluesDto));
    }


    /**
     * 线索异常未处理(超过5天没有了结)
     */
    @PostMapping("/getAbnormalClues")
    @SaCheckLogin
    public ResponseEntity<List<PersonalCluesVo>> getAbnormalClues(@RequestBody ModelCluesDto modelCluesDto) {
        return ResponseEntity.ok(modelCluesService.getAbnormalClues(modelCluesDto));
    }


    /**
     * 线索异常未处理(超过5天没有了结)配置提醒
     */
    @PostMapping("/AbnormalClues")
    @SaCheckLogin
    public ResponseEntity<Boolean> AbnormalClues(@Validated @RequestBody NotificationDto notificationDto) {
        return ResponseEntity.ok(modelCluesService.AbnormalClues(notificationDto));
    }

}