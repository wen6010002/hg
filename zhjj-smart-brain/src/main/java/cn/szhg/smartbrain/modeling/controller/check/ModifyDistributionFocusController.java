package cn.szhg.smartbrain.modeling.controller.check;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.check.CheckFocusRequestDto;
import cn.szhg.smartbrain.modeling.dto.check.ModifyDistributionFocusRequestDto;
import cn.szhg.smartbrain.modeling.service.CheckFocusService;
import cn.szhg.smartbrain.modeling.service.ModifyDistributionFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.CheckFocusVo;
import cn.szhg.smartbrain.modeling.vo.check.ModifyDistributionFocusVo;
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
public class ModifyDistributionFocusController {

    @Autowired
    private ModifyDistributionFocusService modifyDistributionFocusService;


    /**
     * 查验改派集中度列表页
     * @return
     */
    @PostMapping ("/queryModifyDistributionFocus")
    public ResponseEntity<Page<ModifyDistributionFocusVo>> queryModifyDistributionFocus(Page<ModifyDistributionFocusRequestDto> page, @Validated @RequestBody ModifyDistributionFocusRequestDto modifyDistributionFocusRequestDto) {
        return ResponseEntity.ok(modifyDistributionFocusService.queryModifyDistributionFocus(page,modifyDistributionFocusRequestDto));
    }


    /**
     * 查验改派集中度顶部数量统计
     * @return
     */
    @GetMapping ("/getModifyDistributionFocusTop")
    public ResponseEntity<DataTopVo> getModifyDistributionFocusTop() {
        return ResponseEntity.ok(modifyDistributionFocusService.getModifyDistributionFocusTop());
    }

    /**
     * 查验集中度改派详情页
     * @return
     */
    @PostMapping ("/queryModifyDistributionFocusDetail")
    public ResponseEntity<List<CheckDetailResponseVo>> queryModifyDistributionFocusDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(modifyDistributionFocusService.queryModifyDistributionFocusDetail(checkDetailRequestDto));
    }
}
