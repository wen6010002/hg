package cn.szhg.smartbrain.modeling.controller.check;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.check.HitNotCheckRequestDto;
import cn.szhg.smartbrain.modeling.service.HitNotCheckService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.HitNotCheckVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckCustomInformationVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import cn.szhg.api.customsbusiness.vo.check.HitNotCheckInformationVo;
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
public class HitNotCheckController {

    private final HitNotCheckService hitNotCheckService;


    /**
     * 中控未查验列表页
     * @return 中控未查验模型出参
     */
    @PostMapping ("/queryHitNotCheck")
    public ResponseEntity<Page<HitNotCheckVo>> queryHitNotCheck(Page<HitNotCheckRequestDto> page, @Validated @RequestBody HitNotCheckRequestDto hitNotCheckRequestDto) {
        return ResponseEntity.ok(hitNotCheckService.queryHitNotCheck(page,hitNotCheckRequestDto));
    }


    /**
     * 中控未查验顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getHitNotCheckTop")
    public ResponseEntity<DataTopVo> getHitNotCheckTop() {
        return ResponseEntity.ok(hitNotCheckService.getHitNotCheckTop());
    }


    /**
     * 中控未查验详情页
     * @return 货运查验统一回参
     */
    @PostMapping ("/queryHitNotCheckDetail")
    public ResponseEntity<List<CheckDetailResponseVo>> queryHitNotCheckDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(hitNotCheckService.queryHitNotCheckDetail(checkDetailRequestDto));
    }


    /**
     * 中控未查验总览页-查验分布散点
     * @return 货运查验模型散点回参
     */
    @PostMapping ("/queryHitNotCheckSplashed")
    public ResponseEntity<CheckSplashedVo> queryHitNotCheckSplashed(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(hitNotCheckService.queryHitNotCheckSplashed(checkDetailRequestDto));
    }


    /**
     * 中控未查验总览页-基础信息统计
     * @return 货运查验基础信息统计
     */
    @PostMapping ("/queryHitNotCheckCustomInformation")
    public ResponseEntity<CheckCustomInformationVo> queryHitNotCheckCustomInformation(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(hitNotCheckService.queryHitNotCheckCustomInformation(checkDetailRequestDto));
    }


    /**
     * 中控未查验总览页-查验记录详情
     * @return 中控未查验总览页查验记录详情回参
     */
    @PostMapping ("/queryHitNotCheckCheckInformation")
    public ResponseEntity<List<HitNotCheckInformationVo>> queryHitNotCheckCheckInformation(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(hitNotCheckService.queryHitNotCheckCheckInformation(checkDetailRequestDto));
    }
}
