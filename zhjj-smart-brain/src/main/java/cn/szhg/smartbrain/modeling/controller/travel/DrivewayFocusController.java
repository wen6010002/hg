package cn.szhg.smartbrain.modeling.controller.travel;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.travel.TravelPassOutVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.travel.DrivewayFocusRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.service.DrivewayFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckStatisticsVo;
import cn.szhg.smartbrain.modeling.vo.travel.DrivewayFocusVo;
import cn.szhg.smartbrain.modeling.vo.travel.detail.DrivewayFocusDetailVo;
import cn.szhg.smartbrain.modeling.vo.travel.overview.TravelSplashedVo;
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
public class DrivewayFocusController {

    @Autowired
    private DrivewayFocusService drivewayFocusService;


    /**
     * 车道查验集中度列表页
     * @return
     */
    @PostMapping ("/queryDrivewayFocus")
    public ResponseEntity<Page<DrivewayFocusVo>> queryDrivewayFocus(Page<DrivewayFocusRequestDto> page, @Validated @RequestBody DrivewayFocusRequestDto DrivewayFocusRequestDto) {
        return ResponseEntity.ok(drivewayFocusService.queryDrivewayFocus(page,DrivewayFocusRequestDto));
    }


    /**
     * 车道查验集中度顶部数量统计
     * @return
     */
    @GetMapping ("/getDrivewayFocusTop")
    public ResponseEntity<DataTopVo> getDrivewayFocusTop() {
        return ResponseEntity.ok(drivewayFocusService.getDrivewayFocusTop());
    }


    /**
     * 小车道集中详情页
     * @return
     */
    @PostMapping ("/queryDrivewayFocusDetail")
    public ResponseEntity<DrivewayFocusDetailVo> queryDrivewayFocusDetail(@Validated @RequestBody TravelDetailRequestDto travelDetailRequestDto) {
        return ResponseEntity.ok(drivewayFocusService.queryDrivewayFocusDetail(travelDetailRequestDto));
    }


    /**
     * 车道集中度总览页-查验/审批统计
     * @return
     */
    @PostMapping ("/queryTravelStatistics")
    public ResponseEntity<List<CheckStatisticsVo>> queryTravelStatistics(@RequestBody TravelDetailRequestDto travelDetailRequestDto) {
        return ResponseEntity.ok(drivewayFocusService.queryTravelStatistics(travelDetailRequestDto));
    }




    /**
     * 小车道集中总览页-通关分布散点
     * @return
     */
    @PostMapping ("/queryDrivewayFocusSplashed")
    public ResponseEntity<TravelSplashedVo> queryDrivewayFocusSplashed(@RequestBody TravelDetailRequestDto travelDetailRequestDto) {
        return ResponseEntity.ok(drivewayFocusService.queryDrivewayFocusSplashed(travelDetailRequestDto));
    }


    /**
     * 小车道集中总览页-进出境情况
     * @return
     */
    @PostMapping ("/queryDrivewayFocusPassOut")
    public ResponseEntity<List<TravelPassOutVo>> queryDrivewayFocusPassOut(@RequestBody TravelDetailRequestDto travelDetailRequestDto) {
        return ResponseEntity.ok(drivewayFocusService.queryDrivewayFocusPassOut(travelDetailRequestDto));
    }
}
