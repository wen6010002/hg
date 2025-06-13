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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class HitNotCheckController {

    @Autowired
    private HitNotCheckService hitNotCheckService;


    /**
     * 中控未查验列表页
     * @return
     */
    @PostMapping ("/queryHitNotCheck")
    public ResponseEntity<Page<HitNotCheckVo>> queryHitNotCheck(Page<HitNotCheckRequestDto> page, @Validated @RequestBody HitNotCheckRequestDto hitNotCheckRequestDto) {
        return ResponseEntity.ok(hitNotCheckService.queryHitNotCheck(page,hitNotCheckRequestDto));
    }


    /**
     * 中控未查验顶部数量统计
     * @return
     */
    @GetMapping ("/getHitNotCheckTop")
    public ResponseEntity<DataTopVo> getHitNotCheckTop() {
        return ResponseEntity.ok(hitNotCheckService.getHitNotCheckTop());
    }


    /**
     * 中控未查验详情页
     * @return
     */
    @PostMapping ("/queryHitNotCheckDetail")
    public ResponseEntity<List<CheckDetailResponseVo>> queryHitNotCheckDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(hitNotCheckService.queryHitNotCheckDetail(checkDetailRequestDto));
    }


    /**
     * 中控未查验总览页-查验分布散点
     * @return
     */
    @PostMapping ("/queryHitNotCheckSplashed")
    public ResponseEntity<CheckSplashedVo> queryHitNotCheckSplashed(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(hitNotCheckService.queryHitNotCheckSplashed(checkDetailRequestDto));
    }


    /**
     * 中控未查验总览页-通关信息统计
     * @return
     */
    @PostMapping ("/queryHitNotCheckCustomInformation")
    public ResponseEntity<CheckCustomInformationVo> queryHitNotCheckCustomInformation(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(hitNotCheckService.queryHitNotCheckCustomInformation(checkDetailRequestDto));
    }


    /**
     * 中控未查验总览页-查验记录详情
     * @return
     */
    @PostMapping ("/queryHitNotCheckCheckInformation")
    public ResponseEntity<List<HitNotCheckInformationVo>> queryHitNotCheckCheckInformation(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(hitNotCheckService.queryHitNotCheckCheckInformation(checkDetailRequestDto));
    }
}
