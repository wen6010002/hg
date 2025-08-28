package cn.szhg.videoanalysisweb.recognizer.filter;

import cn.szhg.videoanalysisweb.domain.entity.LegaVideoClipEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * 视频置信度过滤器
 */
public class ConfidenceFilter implements ResultFilter {
    private Double confidenceThresh;

    public ConfidenceFilter(Double confidenceThresh) {
        this.confidenceThresh = confidenceThresh;
    }


    @Override
    public List<LegaVideoClipEntity> filter(List<LegaVideoClipEntity> clips) {
        List<LegaVideoClipEntity> result = new ArrayList<>();
        for (LegaVideoClipEntity clip : clips) {
            if (Double.parseDouble(clip.getConfidence()) >= confidenceThresh) {
                result.add(clip);
            }
        }
        return result;
    }

    @Override
    public String getName() {
        return "置信度过滤器";
    }
}
