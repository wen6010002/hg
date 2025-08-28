package cn.szhg.videoanalysisweb.recognizer.filter;

import cn.szhg.videoanalysisweb.domain.entity.LegaVideoClipEntity;
import cn.szhg.videoanalysisweb.recognizer.context.VideoConfigurationContext;
import cn.szhg.videoanalysisweb.utils.DateTimeValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * 帧频率过滤器
 */
public class FrameThreshFilter implements ResultFilter {

    private int frameThresh;

    public FrameThreshFilter(int frame) {
        this.frameThresh = frame;
    }

    @Override
    public List<LegaVideoClipEntity> filter(List<LegaVideoClipEntity> clips) {
        double fameRate = VideoConfigurationContext.getConfiguration().getFrameRate();
        int seconds = (int) (frameThresh / fameRate);
        List<LegaVideoClipEntity> result = new ArrayList<>();
        for (LegaVideoClipEntity clip : clips) {
            if (DateTimeValidator.convertToSeconds(clip.getEndFrame()) - DateTimeValidator.convertToSeconds(clip.getStartFrame()) >= seconds) {
                result.add(clip);
            }
        }
        return result;
    }

    @Override
    public String getName() {
        return "帧频率过滤器";
    }
}
