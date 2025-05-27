package cn.szhg.smartbrain.modeling.controller.integrated;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.integrated.PassValidityRequestDto;
import cn.szhg.smartbrain.modeling.service.PassValidityService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.integrated.PassValidityVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class PassValidityController {

    @Autowired
    private PassValidityService passValidityService;


    /**
     * 通关时效列表页
     * @return
     */
    @PostMapping ("/queryPassValidity")
    public ResponseEntity<Page<PassValidityVo>> queryPassValidity(Page<PassValidityRequestDto> page, @Validated @RequestBody PassValidityRequestDto PassValidityRequestDto) {
        return ResponseEntity.ok(passValidityService.queryPassValidity(page,PassValidityRequestDto));
    }


    /**
     * 通关时效顶部数量统计
     * @return
     */
    @GetMapping ("/getPassValidityTop")
    public ResponseEntity<DataTopVo> getPassValidityTop() {
        return ResponseEntity.ok(passValidityService.getPassValidityTop());
    }
}
