package cn.szhg.videoanalysisweb.recognizer.modifier;

import cn.hutool.core.io.FileUtil;
import cn.szhg.videoanalysisweb.domain.entity.LegaVideoClipEntity;
import cn.szhg.videoanalysisweb.recognizer.context.VideoConfigurationContext;

import java.util.List;

/**
 * 视频帧路径修改器
 */
public class VideoFrameURLModifier implements ResultModifier {

    private final String urlPath;

    public VideoFrameURLModifier(String urlPath) {
        this.urlPath = urlPath;
    }

    @Override
    public List<LegaVideoClipEntity> modify(List<LegaVideoClipEntity> clips) {

        for (int i = 0; i < clips.size(); i++) {
            LegaVideoClipEntity videoClip = clips.get(i);
            String startImageUrl = videoClip.getStartFrameUrl();
            String endImageUrl = videoClip.getEndFrameUrl();
            // 构造文件访问路径
            if (startImageUrl != null) {
                String startPath = urlPath + '/' + startImageUrl;
                videoClip.setStartFrameUrl(startPath);
            } else {
                videoClip.setStartFrameUrl("");
            }
            if (endImageUrl != null) {
                String endPath = urlPath + "/" + endImageUrl;
                videoClip.setEndFrameUrl(endPath);
            } else {
                videoClip.setEndFrameUrl("");
            }
        }
        return clips;
    }

    @Override
    public String getName() {
        return "视频帧路径修改器";
    }
}
