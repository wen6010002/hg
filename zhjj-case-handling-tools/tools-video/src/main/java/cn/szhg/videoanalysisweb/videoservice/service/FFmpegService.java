package cn.szhg.videoanalysisweb.videoservice.service;

import cn.szhg.videoanalysisweb.videoHandler.StreamReader;
import cn.szhg.videoanalysisweb.videoHandler.VideoResult;

import java.time.Duration;
import java.time.Instant;

public interface FFmpegService {

    int getFrameNumber(String filePath);

    double getFrameRate(String filePath);

    /**
     * 使用FFmpeg对视频进行剪切并使用CUDA加速。
     *
     * @param inputPath  输入视频文件路径
     * @param startTime  开始时间点（格式：hh:mm:ss）
     * @param endTime    结束时间点（格式：hh:mm:ss）
     * @param outputPath 输出视频文件路径
     * @return 返回一个包含退出代码和耗时的对象
     */
    VideoResult cutVideoWithCuda(String inputPath, String startTime, String endTime, String outputPath);

    /**
     * 使用FFmpeg将两个视频文件拼接起来并记录所用时间。
     *
     * @param video1Path 第一个视频文件路径
     * @param video2Path 第二个视频文件路径
     * @param outputPath 输出视频文件路径
     * @return 返回一个包含退出代码和耗时的对象
     */
    VideoResult concatenateVideos(String video1Path, String video2Path, String outputPath);
}
