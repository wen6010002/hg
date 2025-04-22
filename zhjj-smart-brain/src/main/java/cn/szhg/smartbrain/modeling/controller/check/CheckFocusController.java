package cn.szhg.smartbrain.modeling.controller.check;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.check.CheckFocusRequestDto;
import cn.szhg.smartbrain.modeling.dto.check.HitNotCheckRequestDto;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CheckFocusMapper;
import cn.szhg.smartbrain.modeling.service.CheckFocusService;
import cn.szhg.smartbrain.modeling.service.HitNotCheckService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.CheckFocusVo;
import cn.szhg.smartbrain.modeling.vo.check.HitNotCheckVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class CheckFocusController {

    @Autowired
    private CheckFocusService checkFocusService;


    /**
     * 查验集中度列表页
     * @return
     */
    @PostMapping ("/queryCheckFocus")
    public ResponseEntity<Page<CheckFocusVo>> queryCheckFocus(Page<CheckFocusRequestDto> page, @Validated @RequestBody CheckFocusRequestDto checkFocusRequestDto) {
        return ResponseEntity.ok(checkFocusService.queryCheckFocus(page,checkFocusRequestDto));
    }


    /**
     * 查验集中度顶部数量统计
     * @return
     */
    @GetMapping ("/getCheckFocusTop")
    public ResponseEntity<DataTopVo> getCheckFocusTop() {
        return ResponseEntity.ok(checkFocusService.getCheckFocusTop());
    }
}
