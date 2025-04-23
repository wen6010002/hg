package cn.szhg.videoanalysisweb.recognizer.module;

import cn.szhg.videoanalysisweb.domain.entity.LegaVideoClipEntity;
import cn.szhg.videoanalysisweb.domain.entity.TreasureVideoEntity;

import java.util.List;

/**
 * 视频识别模型
 */
public interface RecognizerModule {

    String getName();

    List<LegaVideoClipEntity> recognize(String videoPath, Integer speed, double frameRate);
}
