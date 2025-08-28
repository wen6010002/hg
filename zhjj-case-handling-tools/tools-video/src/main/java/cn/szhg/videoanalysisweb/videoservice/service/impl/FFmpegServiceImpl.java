package cn.szhg.videoanalysisweb.videoservice.service.impl;


import cn.szhg.videoanalysisweb.videoHandler.FFmpegWrapper;
import cn.szhg.videoanalysisweb.videoHandler.StreamReader;
import cn.szhg.videoanalysisweb.videoHandler.VideoResult;
import cn.szhg.videoanalysisweb.videoservice.service.FFmpegService;
import lombok.extern.slf4j.Slf4j;
import org.bytedeco.javacv.FFmpegFrameGrabber;
import org.bytedeco.javacv.FrameGrabber;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.Duration;
import java.time.Instant;

@Service
@Slf4j
public class FFmpegServiceImpl implements FFmpegService {

    private static final String mode;

    private static final String ffmpegPath;

    static {
        if (System.getProperty("os.name").toLowerCase().contains("win")) {
            mode = "win";
            ffmpegPath = "C:\\Users\\10045\\ff\\ffmpeg-7.0.2-essentials_build\\ffmpeg-7.0.2-essentials_build\\bin\\ffmpeg.exe";
        } else {
            mode = "linux";
            ffmpegPath = "/usr/bin/ffmpeg";
        }
    }


    public int getFrameNumber(String filePath) {
        log.info("获取帧数：{}", filePath);
        try (FrameGrabber grabber = new FFmpegFrameGrabber(filePath)) {
            grabber.start();
            int numberOfFrames = grabber.getLengthInFrames();
            grabber.stop();
            return numberOfFrames;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Integer.MIN_VALUE;
    }

    public double getFrameRate(String filePath) {

        log.info("获取帧率：{}", filePath);
        try (FrameGrabber grabber = new FFmpegFrameGrabber(filePath)) {
            grabber.start();
            double frameRate = grabber.getFrameRate();
            grabber.stop();
            return frameRate;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Double.MIN_VALUE;
    }

    @Override
    public VideoResult cutVideoWithCuda(String inputPath, String startTime, String endTime, String outputPath) {
        return FFmpegWrapper.cutVideoWithCuda(ffmpegPath, inputPath, startTime, endTime, outputPath);
    }

    @Override
    public VideoResult concatenateVideos( String video1Path, String video2Path, String outputPath) {
        return FFmpegWrapper.concatenateVideos(ffmpegPath, video1Path, video2Path, outputPath);
    }


}
