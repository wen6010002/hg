package cn.szhg.videoanalysisweb.recognizer.modifier;

import cn.hutool.core.date.StopWatch;
import cn.hutool.core.io.FileUtil;
import cn.szhg.videoanalysisweb.domain.entity.LegaVideoClipEntity;
import cn.szhg.videoanalysisweb.recognizer.context.VideoConfigurationContext;
import cn.szhg.videoanalysisweb.utils.DateTimeValidator;
import cn.szhg.videoanalysisweb.utils.video.VideoUtils;
import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.szhg.videoanalysisweb.domain.constant.VideoPathOrDirConstants.IMAGE_DIR;
import static cn.szhg.videoanalysisweb.domain.constant.VideoPathOrDirConstants.PLATE_URL_PATH;

/**
 * 生成视频帧图片URL并保存到视频帧信息中
 */
@Slf4j
public class GenerateVideoFrameURLModifier implements ResultModifier {

    private String imageFileDir;

    public GenerateVideoFrameURLModifier(String imageFileDir) {
        this.imageFileDir = imageFileDir;
        File dir = new File(imageFileDir);
        FileUtil.mkdir(dir);
    }

    @Override
    public List<LegaVideoClipEntity> modify(List<LegaVideoClipEntity> clips) {
        if (clips.isEmpty()) {
            return clips;
        }
        String videoPath = VideoConfigurationContext.getConfiguration().getVideoPath();
        String caseId = VideoConfigurationContext.getConfiguration().getCaseId();
        double frameRate = VideoConfigurationContext.getConfiguration().getFrameRate();
        // 生成图片文件夹
        String dir = imageFileDir + File.separator + caseId;
        FileUtil.mkdir(dir);
        // 获取视频进出对应的图片
        //获取所有视频的开始帧和结束帧
        Set<Integer> frames = clips.stream()
                .map(plate -> List.of(
                        ((int) (DateTimeValidator.convertToSeconds(plate.getStartFrame()) * frameRate))
                        , ((int) (DateTimeValidator.convertToSeconds(plate.getEndFrame()) * frameRate))))
                .flatMap(List::stream).collect(Collectors.toSet());
        // 处理视频帧图片
        Map<Integer, String> frameToPathMap = new HashMap<>();
        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        try {
            frameToPathMap = VideoUtils.fetchFrameByNumbers(videoPath, dir, frames);
        } catch (Exception e) {
            log.error("获取帧图片时发生异常", e);
            e.printStackTrace();
        }
        stopWatch.stop();
        log.info("获取帧图片耗时：{}", stopWatch.getLastTaskTimeMillis());
        // 将帧数对应的图片URL添加到视频帧信息中
        for (int i = 0; i < clips.size(); i++) {
            LegaVideoClipEntity videoClip = clips.get(i);
            // 获取图片URL
            String startImageUrl = frameToPathMap.get(((int) (DateTimeValidator.convertToSeconds(videoClip.getStartFrame()) * frameRate)));
            String endImageUrl = frameToPathMap.get(((int) (DateTimeValidator.convertToSeconds(videoClip.getEndFrame()) * frameRate)));
            videoClip.setStartFrameUrl(startImageUrl);
            videoClip.setEndFrameUrl(endImageUrl);
        }
        return clips;
    }

    @Override
    public String getName() {
        return "生成视频帧切片地址修改器";
    }
}
