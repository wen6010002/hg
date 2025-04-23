package cn.szhg.videoanalysisweb.service;

import com.baomidou.mybatisplus.extension.service.IService;
import cn.szhg.videoanalysisweb.domain.entity.TreasureVideoEntity;

/**
 * 视频浓缩系统文件Service接口
 *
 * @author tduck
 * @date 2023-10-17 10:56:24
 */
public interface TreasureVideoService extends IService<TreasureVideoEntity> {

    /**
     * 将视频文件异步分析
     * @param caseId 专案id
     */
    void asyncAnalysisVideo(String caseId);


    /**
     * 将未完成的视频加入到队列中
     */
    void recoveryReasoningVideo();

}
