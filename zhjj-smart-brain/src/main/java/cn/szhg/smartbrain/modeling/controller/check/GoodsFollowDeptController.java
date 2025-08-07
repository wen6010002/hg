package cn.szhg.smartbrain.modeling.controller.check;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.GoodsFollowDeptRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckCustomInformationVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.GoodsFollowDeptCustomStatisticsVo;
import cn.szhg.smartbrain.modeling.vo.check.GoodsFollowDeptVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.service.GoodsFollowDeptService;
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
public class GoodsFollowDeptController {


    private final GoodsFollowDeptService goodsFollowDeptService;


    /**
     * 连续跟科列表页
     * @return 连续跟科模型出参
     */
    @PostMapping ("/queryGoodsFollowDept")
    public ResponseEntity<Page<GoodsFollowDeptVo>> queryGoodsFollowDept(Page<GoodsFollowDeptRequestDto> page, @Validated @RequestBody GoodsFollowDeptRequestDto goodsFollowDeptRequestDto) {
        return ResponseEntity.ok(goodsFollowDeptService.queryGoodsFollowDept(page,goodsFollowDeptRequestDto));
    }


    /**
     * 连续跟科顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getGoodsFollowDeptTop")
    public ResponseEntity<DataTopVo> getGoodsFollowDeptTop() {
        return ResponseEntity.ok(goodsFollowDeptService.getGoodsFollowDeptTop());
    }

    /**
     * 连续跟科详情页
     * @return 货运查验统一回参
     */
    @PostMapping ("/queryGoodsFollowDeptDetail")
    public ResponseEntity<List<CheckDetailResponseVo>> queryGoodsFollowDeptDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(goodsFollowDeptService.queryGoodsFollowDeptDetail(checkDetailRequestDto));
    }


    /**
     * 连续跟科总览页-通关统计
     * @return 连续跟科模型
     */
    @PostMapping ("/queryGoodsFollowDeptCustomStatistics")
    public ResponseEntity<List<GoodsFollowDeptCustomStatisticsVo>> queryGoodsFollowDeptCustomStatistics(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(goodsFollowDeptService.queryGoodsFollowDeptCustomStatistics(checkDetailRequestDto));
    }


    /**
     * 连续跟科总览页-通关分布散点
     * @return 货运查验模型散点回参
     */
    @PostMapping ("/queryGoodsFollowDeptSplashed")
    public ResponseEntity<CheckSplashedVo> queryGoodsFollowDeptSplashed(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(goodsFollowDeptService.queryGoodsFollowDeptSplashed(checkDetailRequestDto));
    }

    /**
     * 连续跟科总览页-基础信息统计
     * @return 货运查验基础信息统计
     */
    @PostMapping ("/queryGoodsFollowDeptCustomInformation")
    public ResponseEntity<CheckCustomInformationVo> queryGoodsFollowDeptCustomInformation(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(goodsFollowDeptService.queryGoodsFollowDeptCustomInformation(checkDetailRequestDto));
    }
}
