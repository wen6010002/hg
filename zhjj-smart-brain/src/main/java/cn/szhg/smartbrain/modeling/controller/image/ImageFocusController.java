package cn.szhg.smartbrain.modeling.controller.image;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.image.ImageFocusRequestDto;
import cn.szhg.smartbrain.modeling.service.ImageFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckStatisticsVo;
import cn.szhg.smartbrain.modeling.vo.image.ImageFocusVo;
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
public class ImageFocusController {


    private final ImageFocusService imageFocusService;


    /**
     * 审像查验集中度列表页
     * @return 审像查验集中度列表页回参
     */
    @PostMapping ("/queryImageFocus")
    public ResponseEntity<Page<ImageFocusVo>> queryImageFocus(Page<ImageFocusRequestDto> page, @Validated @RequestBody ImageFocusRequestDto ImageFocusRequestDto) {
        return ResponseEntity.ok(imageFocusService.queryImageFocus(page,ImageFocusRequestDto));
    }


    /**
     * 审像查验集中度顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getImageFocusTop")
    public ResponseEntity<DataTopVo> getImageFocusTop() {
        return ResponseEntity.ok(imageFocusService.getImageFocusTop());
    }

    /**
     * 审像查验集中度详情页
     * @return 货运查验统一回参
     */
    @PostMapping ("/queryImageFocusDetail")
    public ResponseEntity<List<CheckDetailResponseVo>> queryImageFocusDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(imageFocusService.queryImageFocusDetail(checkDetailRequestDto));
    }


    /**
     * 审像集中度总览页-查验/审批统计
     * @return todo
     */
    @PostMapping ("/queryImageFocusStatistics")
    public ResponseEntity<List<CheckStatisticsVo>> queryImageFocusStatistics(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(imageFocusService.queryImageFocusStatistics(checkDetailRequestDto));
    }


    /**
     * 审像集中度总览页-查验分布散点
     * @return 货运查验模型散点回参
     */
    @PostMapping ("/queryImageFocusSplashed")
    public ResponseEntity<CheckSplashedVo> queryImageFocusSplashed(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(imageFocusService.queryImageFocusSplashed(checkDetailRequestDto));
    }
}
