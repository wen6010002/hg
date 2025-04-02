package cn.szhg.videoanalysisweb.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;

import cn.szhg.videoanalysisweb.dto.PlaceMapDto;
import cn.szhg.videoanalysisweb.dto.PlaceTrajectoryDto;
import cn.szhg.videoanalysisweb.entity.LegaVideoClipEntity;
import cn.szhg.videoanalysisweb.result.Result;
import cn.szhg.videoanalysisweb.vo.PlaceMapVo;
import cn.szhg.videoanalysisweb.vo.VideoChangeVo;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface LegaVideoClipService extends IService<LegaVideoClipEntity> {
//    List<LegaVideoClipEntity> findUserByTaskId(String taskId);
//
//    List<LegaVideoClipEntity> plateCorrectnessFilter(List<LegaVideoClipEntity> list);

    Boolean mergeIds(LegaVideoClipEntity legaVideoClip);

    PlaceMapVo getPlaceMap(String place, String caseId);

    Result<List<LegaVideoClipEntity>> listLegaVideoClip(LegaVideoClipEntity videoClip);

    List<VideoChangeVo> getVideoTimeIsBadInfo(List<String> videoIds);

    Boolean updateVidelTimeAndLocation(List<VideoChangeVo> videoChangeVos);

    List<PlaceMapDto> placeFrameImg(String caseId, String place) throws Exception;

    ResponseEntity<Resource> placeFrameVideoExport(String caseId, String plate) throws Exception;

    // 根据caseId和车牌信息获取合并视频
    void saveMergeVideoByCaseIdAndPlate(String caseId, String plate);

    void saveMergeVideoByVideoId(String videoId);

    void deleteMergeVideoByCaseIdAndPlate(String caseId, String plate);

    void deleteMergerVideoByVideoId(String videoId);

    void deleteMergeVideoByCaseId(String caseId);


    void deleteFrameImageFileByCaseId(String caseId);

    List<PlaceTrajectoryDto> placeFrameImgList(String caseId, String tagRemark) throws Exception;

}
