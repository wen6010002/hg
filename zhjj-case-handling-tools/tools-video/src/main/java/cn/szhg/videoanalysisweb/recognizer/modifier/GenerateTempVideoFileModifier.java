package cn.szhg.videoanalysisweb.recognizer.modifier;

import cn.hutool.core.date.StopWatch;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.szhg.videoanalysisweb.domain.entity.LegaVideoClipEntity;
import cn.szhg.videoanalysisweb.recognizer.context.VideoConfigurationContext;
import cn.szhg.videoanalysisweb.utils.DateTimeValidator;
import cn.szhg.videoanalysisweb.utils.video.VideoUtils;
import cn.szhg.videoanalysisweb.videoservice.service.FFmpegService;
import lombok.extern.slf4j.Slf4j;


import java.util.List;

/**
 * 生成视频临时切片
 */
@Slf4j
public class GenerateTempVideoFileModifier implements ResultModifier {

    private final String uploadDir;

    private final String module;

    private final FFmpegService ffmpegService;

    public GenerateTempVideoFileModifier(String uploadDir, String module, FFmpegService ffmpegService) {
        this.uploadDir= uploadDir;
        this.module = module;
        if (!FileUtil.exist(uploadDir + '/' + module)) {
            FileUtil.mkdir(uploadDir + '/' + module);
        }
        this.ffmpegService = ffmpegService;
    }

    @Override
    public List<LegaVideoClipEntity> modify(List<LegaVideoClipEntity> clips) {
        if (clips.isEmpty()) {
            return clips;
        }
        String videoPath = VideoConfigurationContext.getConfiguration().getVideoPath();
        double frameRate = VideoConfigurationContext.getConfiguration().getFrameRate();
        String caseId = VideoConfigurationContext.getConfiguration().getCaseId();

        String dirPath = uploadDir + '/' + module + '/' + caseId;
        FileUtil.mkdir(dirPath);
        // 将帧数对应的图片URL添加到视频帧信息中
        for (int i = 0; i < clips.size(); i++) {
            LegaVideoClipEntity videoClip = clips.get(i);
            // 获取视频的时间和位置
            int startSecond = DateTimeValidator.convertToSeconds(videoClip.getStartFrame());
            int endSecond = DateTimeValidator.convertToSeconds(videoClip.getEndFrame());

            StopWatch stopWatch = StopWatch.create("生成视频帧图片URL");
            String filename = IdUtil.simpleUUID() + cn.hutool.core.util.CharUtil.DOT + "mp4";
            String tempFilePath = dirPath + '/' + filename;
            stopWatch.start();
//            try {
//                ffmpegService.cutVideoWithCuda(videoPath, videoClip.getStartFrame(), videoClip.getEndFrame(), tempFilePath);
//            } catch (Exception e) {
//                log.error("使用ffmpeg裁剪视频失败,切换为使用VideoUtils");
//                VideoUtils.clipVideo(videoPath, tempFilePath, startSecond, endSecond - startSecond + 1);
//            }

            VideoUtils.clipVideo(videoPath, tempFilePath, startSecond, endSecond - startSecond + 1);


            stopWatch.stop();
            log.info("开始时间: {},结束时间:{},地址:{},耗时:{}s", startSecond, endSecond, tempFilePath, stopWatch.getTotalTimeSeconds());
            videoClip.setTempVideoFilePath(module + '/' + caseId + '/' + filename);
        }
        return clips;
    }

    @Override
    public String getName() {
        return "生成视频临时切片修改器";
    }
}
