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
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckCustomInformationVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckInsApprovalVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.VirtualLocalVo;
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

    /**
     * 查验集中度改派总览页-虚拟实体信息（若存在）
     * @return
     */
    @PostMapping ("/queryModifyFocusVirtual")
    public ResponseEntity<List<VirtualLocalVo>> queryModifyDistributionFocusVirtual(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(modifyDistributionFocusService.queryModifyDistributionFocusVirtual(checkDetailRequestDto));
    }

    /**
     * 查验集中度改派总览页-查验分布散点
     * @return
     */
    @PostMapping ("/queryModifyFocusSplashed")
    public ResponseEntity<CheckSplashedVo> queryModifyDistributionFocusSplashed(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(modifyDistributionFocusService.queryModifyDistributionFocusSplashed(checkDetailRequestDto));
    }

    /**
     * 查验集中度改派总览页-基础信息统计
     * @return
     */
    @PostMapping ("/queryModifyFocusCustomInformation")
    public ResponseEntity<CheckCustomInformationVo> queryModifyDistributionFocusCustomInformation(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(modifyDistributionFocusService.queryModifyDistributionFocusCustomInformation(checkDetailRequestDto));
    }

    /**
     * 查验集中度改派总览页-查验审批分布
     * @return
     */
    @PostMapping ("/queryModifyFocusInsApproval")
    public ResponseEntity<List<CheckInsApprovalVo> > queryModifyDistributionFocusInsApproval(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(modifyDistributionFocusService.queryModifyDistributionFocusInsApproval(checkDetailRequestDto));
    }
}
