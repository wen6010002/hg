package cn.szhg.smartbrain.modeling.controller.travel;


import cn.szhg.api.customsbusiness.dto.travel.TravelHallDetailDto;
import cn.szhg.api.customsbusiness.vo.travel.TravelHallDetailVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.travel.TravelHallRequestDto;
import cn.szhg.smartbrain.modeling.service.TravelHallService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.TravelHallVo;
import cn.szhg.smartbrain.modeling.vo.travel.overview.PeerRelationshipVo;
import cn.szhg.smartbrain.modeling.vo.travel.overview.TravelHallSplashedVo;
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
public class TravelHallController {


    private final TravelHallService travelHallService;


    /**
     * 旅检大厅列表页
     * @return 旅检大厅模型出参
     */
    @PostMapping ("/queryTravelHall")
    public ResponseEntity<Page<TravelHallVo>> queryTravelHall(Page<TravelHallRequestDto> page, @Validated @RequestBody TravelHallRequestDto TravelHallRequestDto) {
        return ResponseEntity.ok(travelHallService.queryTravelHall(page,TravelHallRequestDto));
    }


    /**
     * 旅检大厅顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getTravelHallTop")
    public ResponseEntity<DataTopVo> getTravelHallTop() {
        return ResponseEntity.ok(travelHallService.getTravelHallTop());
    }

    /**
     * 旅检大厅详情页
     * @return 旅检大厅模型详细返回参数
     */
    @PostMapping ("/queryTravelHallDetail")
    public ResponseEntity<List<TravelHallDetailVo>> queryTravelHallDetail(@RequestBody TravelHallDetailDto travelHallDetailDto) {
        return ResponseEntity.ok(travelHallService.queryTravelHallDetail(travelHallDetailDto));
    }


    /**
     * 旅检大厅总览页-团伙散点
     * @return 旅检模型散点回参
     */
    @PostMapping ("/queryTravelHallSplashed")
    public ResponseEntity<TravelHallSplashedVo> queryTravelHallSplashed(@RequestBody TravelHallDetailDto travelHallDetailDto) {
        return ResponseEntity.ok(travelHallService.queryTravelDrivewaySplashed(travelHallDetailDto));
    }


    /**
     * 旅检大厅总览页-同行关系
     * @return 同行关系回参
     */
    @PostMapping ("/queryPeerRelationship")
    public ResponseEntity<List<PeerRelationshipVo>> queryPeerRelationship(@RequestBody TravelHallDetailDto travelHallDetailDto) {
        return ResponseEntity.ok(travelHallService.queryPeerRelationship(travelHallDetailDto));
    }
}
