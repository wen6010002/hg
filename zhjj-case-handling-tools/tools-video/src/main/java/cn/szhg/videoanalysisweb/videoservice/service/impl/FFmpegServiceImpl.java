package cn.szhg.videoanalysisweb.videoservice.service.impl;


import cn.szhg.videoanalysisweb.videoservice.service.FFmpegService;
import lombok.extern.slf4j.Slf4j;
import org.bytedeco.javacv.FFmpegFrameGrabber;
import org.bytedeco.javacv.FrameGrabber;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class FFmpegServiceImpl implements FFmpegService {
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


}
