package cn.szhg.videoanalysisweb.recognizer.filter;

import cn.szhg.videoanalysisweb.domain.entity.LegaVideoClipEntity;

import java.util.List;

public interface ResultFilter {

    String getName();

    List<LegaVideoClipEntity> filter(List<LegaVideoClipEntity> clips);
}
