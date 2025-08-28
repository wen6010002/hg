package cn.szhg.smartbrain.modeling.controller.travel;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.travel.TravelDrivewayRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.service.TravelDrivewayService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.TravelDrivewayVo;
import cn.szhg.smartbrain.modeling.vo.travel.detail.TravelDrivewayDetailVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelPassOutVo;
import cn.szhg.smartbrain.modeling.vo.travel.overview.TravelSplashedVo;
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
public class TravelDrivewayController {


    private final TravelDrivewayService travelDrivewayService;


    /**
     * 小车道连续跟科列表页
     * @return 小车道跟科模型出参
     */
    @PostMapping ("/queryTravelDriveway")
    public ResponseEntity<Page<TravelDrivewayVo>> queryTravelDriveway(Page<TravelDrivewayRequestDto> page, @Validated @RequestBody TravelDrivewayRequestDto travelDrivewayRequestDto) {
        return ResponseEntity.ok(travelDrivewayService.queryTravelDriveway(page,travelDrivewayRequestDto));
    }


    /**
     * 小车道连续跟科顶部数量统计
     * @return  模型顶部数量统计
     */
    @GetMapping ("/getTravelDrivewayTop")
    public ResponseEntity<DataTopVo> getTravelDrivewayTop() {
        return ResponseEntity.ok(travelDrivewayService.getTravelDrivewayTop());
    }



    /**
     * 小车道连续跟科详情页
     * @return  小车道跟科模型详细回参
     */
    @PostMapping ("/queryTravelDrivewayDetail")
    public ResponseEntity<TravelDrivewayDetailVo> queryTravelDrivewayDetail(@Validated @RequestBody TravelDetailRequestDto travelDetailRequestDto) {
        return ResponseEntity.ok(travelDrivewayService.queryTravelDrivewayDetail(travelDetailRequestDto));
    }


    /**
     * 小车道跟科总览页-通关分布散点
     * @return 旅检模型散点回参
     */
    @PostMapping ("/queryTravelDrivewaySplashed")
    public ResponseEntity<TravelSplashedVo> queryTravelDrivewaySplashed(@RequestBody TravelDetailRequestDto travelDetailRequestDto) {
        return ResponseEntity.ok(travelDrivewayService.queryTravelDrivewaySplashed(travelDetailRequestDto));
    }


    /**
     * 小车道跟科总览页-进出境情况
     * @return 旅检模型散点回参
     */
    @PostMapping ("/queryTravelDrivewayPassOut")
    public ResponseEntity<List<TravelPassOutVo>> queryTravelDrivewayPassOut(@RequestBody TravelDetailRequestDto travelDetailRequestDto) {
        return ResponseEntity.ok(travelDrivewayService.queryTravelDrivewayPassOut(travelDetailRequestDto));
    }
}
