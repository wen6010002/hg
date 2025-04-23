package cn.szhg.videoanalysisweb.recognizer.modifier;

import cn.szhg.videoanalysisweb.domain.entity.LegaVideoClipEntity;

import java.util.List;

public interface ResultModifier {
    String getName();

    List<LegaVideoClipEntity> modify(List<LegaVideoClipEntity> clips);
}
