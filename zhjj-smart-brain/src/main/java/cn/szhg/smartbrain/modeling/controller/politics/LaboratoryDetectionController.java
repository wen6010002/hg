package cn.szhg.smartbrain.modeling.controller.politics;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.politics.LaboratoryDetectionRequestDto;
import cn.szhg.smartbrain.modeling.service.LaboratoryDetectionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.LaboratoryDetectionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class LaboratoryDetectionController {

    @Autowired
    private LaboratoryDetectionService LaboratoryDetectionService;


    /**
     * 出口管制实验室检测列表页
     * @return
     */
    @PostMapping ("/queryLaboratoryDetection")
    public ResponseEntity<Page<LaboratoryDetectionVo>> queryLaboratoryDetection(Page<LaboratoryDetectionRequestDto> page, @Validated @RequestBody LaboratoryDetectionRequestDto LaboratoryDetectionRequestDto) {
        return ResponseEntity.ok(LaboratoryDetectionService.queryLaboratoryDetection(page,LaboratoryDetectionRequestDto));
    }


    /**
     *出口管制实验室检测顶部数量统计
     * @return
     */
    @GetMapping ("/getLaboratoryDetectionTop")
    public ResponseEntity<DataTopVo> getLaboratoryDetectionTop() {
        return ResponseEntity.ok(LaboratoryDetectionService.getLaboratoryDetectionTop());
    }
}
