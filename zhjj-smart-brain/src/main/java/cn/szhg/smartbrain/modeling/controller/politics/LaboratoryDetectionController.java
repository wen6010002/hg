package cn.szhg.smartbrain.modeling.controller.politics;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.politics.LaboratoryDetectionRequestDto;
import cn.szhg.smartbrain.modeling.service.LaboratoryDetectionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.LaboratoryDetectionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;




/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
@RequiredArgsConstructor
public class LaboratoryDetectionController {


    private final LaboratoryDetectionService laboratoryDetectionService;


    /**
     * 出口管制实验室检测列表页
     * @return 出口管制实验室检测详情回参
     */
    @PostMapping ("/queryLaboratoryDetection")
    public ResponseEntity<Page<LaboratoryDetectionVo>> queryLaboratoryDetection(Page<LaboratoryDetectionRequestDto> page, @Validated @RequestBody LaboratoryDetectionRequestDto LaboratoryDetectionRequestDto) {
        return ResponseEntity.ok(laboratoryDetectionService.queryLaboratoryDetection(page,LaboratoryDetectionRequestDto));
    }


    /**
     *出口管制实验室检测顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getLaboratoryDetectionTop")
    public ResponseEntity<DataTopVo> getLaboratoryDetectionTop() {
        return ResponseEntity.ok(laboratoryDetectionService.getLaboratoryDetectionTop());
    }

    /**
     * 出口管制实验室检测详情页
     * @return 货运查验统一回参
     */
    @PostMapping ("/queryLaboratoryDetectionDetail")
    public ResponseEntity<CheckDetailResponseVo> queryLaboratoryDetectionDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(laboratoryDetectionService.queryLaboratoryDetectionDetail(checkDetailRequestDto));
    }
}
