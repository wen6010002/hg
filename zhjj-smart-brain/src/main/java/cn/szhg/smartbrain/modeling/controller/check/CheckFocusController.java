package cn.szhg.smartbrain.modeling.controller.check;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.check.VirtualVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.check.CheckFocusRequestDto;
import cn.szhg.smartbrain.modeling.service.CheckFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.CheckFocusVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckCustomInformationVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckStatisticsVo;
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

    /**
     * 查验集中度详情页
     * @return
     */
    @PostMapping ("/queryCheckFocusDetail")
    public ResponseEntity<List<CheckDetailResponseVo>> queryCheckFocusDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(checkFocusService.queryCheckFocusDetail(checkDetailRequestDto));
    }

    /**
     * 查验集中度总览页-虚拟实体信息（若存在）
     * @return
     */
    @PostMapping ("/queryVirtual")
    public ResponseEntity<List<VirtualLocalVo>> queryVirtual(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(checkFocusService.queryVirtual(checkDetailRequestDto));
    }


    /**
     * 查验集中度总览页-查验/审批统计
     * @return
     */
    @PostMapping ("/queryCheckStatistics")
    public ResponseEntity<List<CheckStatisticsVo>> queryCheckStatistics(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(checkFocusService.queryCheckStatistics(checkDetailRequestDto));
    }


    /**
     * 查验集中度总览页-查验分布散点
     * @return
     */
//    @PostMapping ("/queryCheckFocusSplashed")
//    public ResponseEntity<CheckSplashedVo> queryCheckFocusSplashed(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
//        return ResponseEntity.ok(checkFocusService.queryCheckFocusSplashed(checkDetailRequestDto));
//    }

    /**
     * 查验集中度总览页-查验改派详情
     * @return
     */
//    @PostMapping ("/queryReassignment")
//    public ResponseEntity<CheckSplashedVo> queryReassignment(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
//        return ResponseEntity.ok(checkFocusService.queryReassignment(checkDetailRequestDto));
//    }


    /**
     * 查验集中度总览页-基础信息统计
     * @return
     */
//    @PostMapping ("/queryCheckFocusCustomInformation")
//    public ResponseEntity<CheckCustomInformationVo> queryCheckFocusCustomInformation(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
//        return ResponseEntity.ok(checkFocusService.queryCheckFocusCustomInformation(checkDetailRequestDto));
//    }


    /**
     * 查验集中度总览页-查验审批分布
     * @return
     */
//    @PostMapping ("/queryCheckFocusInsApproval")
//    public ResponseEntity<CheckCustomInformationVo> queryCheckFocusInsApproval(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
//        return ResponseEntity.ok(checkFocusService.queryCheckFocusInsApproval(checkDetailRequestDto));
//    }
}

