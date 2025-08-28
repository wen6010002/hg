package cn.szhg.videoanalysisweb.controller;


import cn.szhg.videoanalysisweb.domain.entity.LegaVideoClipEntity;
import cn.szhg.videoanalysisweb.domain.vo.PlaceMapVo;
import cn.szhg.videoanalysisweb.domain.vo.VideoChangeVo;
import cn.szhg.videoanalysisweb.domain.vo.VideoChangeVo2;
import cn.szhg.videoanalysisweb.domain.vo.VideoChangeVos;
import cn.szhg.videoanalysisweb.result.Result;
import cn.szhg.videoanalysisweb.service.LegaVideoClipService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 视频浓缩系统-切片
 *
 * @author tduck
 * @since 2023-10-18 15:20:48
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/tduck-api/treasure/slice/summary")
public class TreasureSliceSummaryController {


    private final LegaVideoClipService legaVideoClipService;

    /**
     * 查询视频浓缩系统-列表查询切片列表
     */
    @GetMapping("/list")
    public Result<?> queryList(LegaVideoClipEntity videoClip) {
        return legaVideoClipService.listLegaVideoClip(videoClip);
    }


    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody LegaVideoClipEntity treasureSliceSummary) {

        return Result.success(legaVideoClipService.mergeIds(treasureSliceSummary));
    }


    @PostMapping("/placeEchart")
    public Result<PlaceMapVo> placeMap(String place, String caseId) {
        return Result.success(legaVideoClipService.getPlaceMap(place,caseId));
    }

    @PostMapping("/noVideo")
    public Result<List<VideoChangeVo>> videoTimeIsBad(@RequestBody VideoChangeVo2 videoChangeVo2) {
        if (videoChangeVo2 == null || videoChangeVo2.getVideoIds().isEmpty()) {
            return Result.failed("视频ID列表不能为空");
        }
        return Result.success(legaVideoClipService.getVideoTimeIsBadInfo(videoChangeVo2.getVideoIds()));
    }


    /**
     * 手动矫正车牌弹窗
     * @param videoChangeVos
     * @return
     */
    @PostMapping("/updateNoVideo")
    public Result<?> updateNoVideo(@RequestBody VideoChangeVos videoChangeVos) {
        if (videoChangeVos == null || videoChangeVos.getVideoChangeVos().isEmpty()) {
            return Result.failed("不能为空");
        }
        return Result.success(legaVideoClipService.updateVidelTimeAndLocation(videoChangeVos.getVideoChangeVos()));
    }


    /**
     * @param caseId 任务id
     * @param plate 车牌号
     * @return
     * @throws Exception
     */
    @GetMapping("/placeFrameImg")
    public Result<?> placeFrameImg(String caseId,String plate) throws Exception {
        return Result.success(legaVideoClipService.placeFrameImg(caseId,plate));
    }

    /**
     * @return
     * @throws Exception
     */
    @GetMapping("/placeFrameVideoExport")
    public ResponseEntity<Resource> placeFrameVideoExport(String caseId,String plate) throws Exception {
        return legaVideoClipService.placeFrameVideoExport(caseId,plate);
    }

    /**
     * @param caseId 任务id
     * @param tagRemark 标签名
     * @return
     * @throws Exception
     */
    @GetMapping("/placeFrameImgList")
    public Result<?> placeFrameImgList(String caseId,String tagRemark) throws Exception {
        return Result.success(legaVideoClipService.placeFrameImgList(caseId,tagRemark));
    }

}
