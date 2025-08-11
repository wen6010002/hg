package cn.szhg.smartbrain.modeling.controller.check;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.check.CheckFocusRequestDto;
import cn.szhg.smartbrain.modeling.service.CheckFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.CheckFocusVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.*;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
@RequiredArgsConstructor
public class CheckFocusController {

    private final CheckFocusService checkFocusService;


    /**
     * 查验集中度列表页
     * @return 查验集中模型回参
     */
    @PostMapping ("/queryCheckFocus")
    public ResponseEntity<Page<CheckFocusVo>> queryCheckFocus(Page<CheckFocusRequestDto> page, @Validated @RequestBody CheckFocusRequestDto checkFocusRequestDto) {
        return ResponseEntity.ok(checkFocusService.queryCheckFocus(page,checkFocusRequestDto));
    }


    /**
     * 查验集中度顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getCheckFocusTop")
    public ResponseEntity<DataTopVo> getCheckFocusTop() {
        return ResponseEntity.ok(checkFocusService.getCheckFocusTop());
    }

    /**
     * 查验集中度详情页
     * @return 货运查验统一回参
     */
    @PostMapping ("/queryCheckFocusDetail")
    public ResponseEntity<List<CheckDetailResponseVo>> queryCheckFocusDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(checkFocusService.queryCheckFocusDetail(checkDetailRequestDto));
    }

    /**
     * 查验集中度总览页-虚拟实体信息（若存在）
     * @return 虚拟实体统一回参
     */
    @PostMapping ("/queryCheckFocusVirtual")
    public ResponseEntity<List<VirtualLocalVo>> queryCheckFocusVirtual(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(checkFocusService.queryCheckFocusVirtual(checkDetailRequestDto));
    }


    /**
     * 查验集中度总览页-查验/审批统计
     * @return 虚拟实体统一回参
     */
    @PostMapping ("/queryCheckStatistics")
    public ResponseEntity<List<CheckStatisticsVo>> queryCheckStatistics(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(checkFocusService.queryCheckStatistics(checkDetailRequestDto));
    }


    /**
     * 查验集中度总览页-查验分布散点
     * @return 货运查验模型散点回参
     */
    @PostMapping ("/queryCheckFocusSplashed")
    public ResponseEntity<CheckSplashedVo> queryCheckFocusSplashed(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(checkFocusService.queryCheckFocusSplashed(checkDetailRequestDto));
    }

    /**
     * 查验集中度总览页-查验改派详情
     * @return 查验集中度总览页-查验改派返回
     */
    @PostMapping ("/queryReassignment")
    public ResponseEntity<CheckReassignmentVo> queryReassignment(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(checkFocusService.queryReassignment(checkDetailRequestDto));
    }


    /**
     * 查验集中度总览页-基础信息统计
     * @return 货运查验基础信息统计
     */
    @PostMapping ("/queryCheckFocusCustomInformation")
    public ResponseEntity<CheckCustomInformationVo> queryCheckFocusCustomInformation(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(checkFocusService.queryCheckFocusCustomInformation(checkDetailRequestDto));
    }


    /**
     * 查验集中度总览页-查验审批分布
     * @return 货运查验审批分布统计
     */
    @PostMapping ("/queryCheckFocusInsApproval")
    public ResponseEntity<List<CheckInsApprovalVo> > queryCheckFocusInsApproval(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(checkFocusService.queryCheckFocusInsApproval(checkDetailRequestDto));
    }
}

