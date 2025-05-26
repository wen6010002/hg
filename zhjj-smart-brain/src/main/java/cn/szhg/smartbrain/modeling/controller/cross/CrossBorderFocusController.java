package cn.szhg.smartbrain.modeling.controller.cross;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.cross.CrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.service.CrossBorderFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.cross.CrossBorderFocusVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class CrossBorderFocusController {

    @Autowired
    private CrossBorderFocusService CrossBorderFocusService;


    /**
     * 电商查验集中度列表页
     * @return
     */
    @PostMapping ("/queryCrossBorderFocus")
    public ResponseEntity<Page<CrossBorderFocusVo>> queryCrossBorderFocus(Page<CrossBorderFocusRequestDto> page, @Validated @RequestBody CrossBorderFocusRequestDto CrossBorderFocusRequestDto) {
        return ResponseEntity.ok(CrossBorderFocusService.queryCrossBorderFocus(page,CrossBorderFocusRequestDto));
    }


    /**
     * 电商查验集中度顶部数量统计
     * @return
     */
    @GetMapping ("/getCrossBorderFocusTop")
    public ResponseEntity<DataTopVo> getCrossBorderFocusTop() {
        return ResponseEntity.ok(CrossBorderFocusService.getCrossBorderFocusTop());
    }
}
