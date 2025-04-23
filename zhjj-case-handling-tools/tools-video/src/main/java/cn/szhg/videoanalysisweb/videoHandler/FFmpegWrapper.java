package cn.szhg.videoanalysisweb.videoHandler;

import cn.hutool.core.date.StopWatch;
import cn.szhg.videoanalysisweb.utils.video.VideoUtils;
import lombok.extern.slf4j.Slf4j;

import java.time.Duration;
import java.time.Instant;

@Slf4j
public class FFmpegWrapper {

    /**
     * 使用FFmpeg对视频进行剪切并使用CUDA加速。
     *
     * @param ffmpegPath FFmpeg可执行文件的路径
     * @param inputPath 输入视频文件路径
     * @param startTime 开始时间点（格式：hh:mm:ss）
     * @param endTime 结束时间点（格式：hh:mm:ss）
     * @param outputPath 输出视频文件路径
     * @return 返回一个包含退出代码和耗时的对象
     */
    public static VideoResult cutVideoWithCuda(String ffmpegPath, String inputPath, String startTime, String endTime, String outputPath) {
        // 记录开始时间
        Instant start = Instant.now();

        // 设置FFmpeg命令及其参数
        ProcessBuilder pb = new ProcessBuilder(
                ffmpegPath,
                "-hwaccel", "cuda",
                "-i", inputPath,
                "-ss", startTime,
                "-to", endTime,
                "-c:v", "h264_nvenc",
                "-b:v", "5M",
                outputPath);
        //usr/bin/ffmpeg  -hwaccel cuda -i /mydir/tduckUpload/792d35123fde4d9790e43186e781d294.mp4 -ss 00:00:30 -to 00:00:40 -c:v h264_nvenc -b:v 5M /mydir/output2.mp4

        try {
            // 启动进程
            Process process = pb.start();

            // 使用独立线程读取标准输出和标准错误
            StreamReader errorReader = new StreamReader(process.getErrorStream());

            Thread errorThread = new Thread(errorReader);

            errorThread.start();

            // 等待进程结束并获取退出值
            int exitCode = process.waitFor();

            // 确保读取线程完成
            errorThread.join();

            // 计算耗时
            Duration duration = Duration.between(start, Instant.now());

            // 返回结果
            return new VideoResult(exitCode, duration.toMillis(), null, errorReader.getLog());

        } catch (Exception e) {
            log.info("Error executing FFmpeg: {}", e.getMessage());
            // 如果发生异常，返回错误代码和耗时0
            return new VideoResult(-1, Duration.between(start, Instant.now()).toMillis(), "", e.getMessage());
        }
    }


    /**
     * 使用FFmpeg将两个视频文件拼接起来并记录所用时间。
     *
     * @param ffmpegPath FFmpeg可执行文件的路径
     * @param video1Path 第一个视频文件路径
     * @param video2Path 第二个视频文件路径
     * @param outputPath 输出视频文件路径
     * @return 返回一个包含退出代码和耗时的对象
     */
    public static VideoResult concatenateVideos(String ffmpegPath, String video1Path, String video2Path, String outputPath) {
        // 记录开始时间
        Instant start = Instant.now();

        // 设置FFmpeg命令及其参数
        ProcessBuilder pb = new ProcessBuilder(
                ffmpegPath,
                "-i", video1Path,
                "-i", video2Path,
                "-filter_complex",
                "[0:v]scale=1280:720,setsar=1:1[v0];" +
                        "[1:v]scale=1280:720,setsar=1:1[v1];" +
                        "[v0][0:a][v1][1:a]concat=n=2:v=1:a=1[v][a]",
                "-map", "[v]",
                "-map", "[a]",
                "-b:v", "5M",
                outputPath);

        try {
            // 启动进程
            Process process = pb.start();

            // 使用独立线程读取标准输出和标准错误
            StreamReader errorReader = new StreamReader(process.getErrorStream());

            Thread errorThread = new Thread(errorReader);

            errorThread.start();

            // 等待进程结束并获取退出值
            int exitCode = process.waitFor();

            // 确保读取线程完成
            errorThread.join();

            // 计算耗时
            Duration duration = Duration.between(start, Instant.now());

            // 返回结果
            return new VideoResult(exitCode, duration.toMillis(), null, errorReader.getLog());

        } catch (Exception e) {
            log.info(e.getMessage());
            // 如果发生异常，返回错误代码和耗时0
            return new VideoResult(-1, Duration.between(start, Instant.now()).toMillis(), "", e.getMessage());
        }
    }



    /**
     * 使用FFmpeg进行视频转码并记录所用时间。
     *
     * @param ffmpegPath  FFmpeg可执行文件的路径
     * @param inputFile   输入视频文件路径
     * @param outputFile  输出视频文件路径
     * @return 返回一个包含退出代码和耗时的对象
     */
    public static VideoResult executeFfmpeg(String ffmpegPath, String inputFile, String outputFile) {
        // 记录开始时间
        Instant start = Instant.now();

        // 设置FFmpeg命令及其参数
        ProcessBuilder pb = new ProcessBuilder(ffmpegPath, "-i", inputFile,
                "-c:v", "h264_nvenc", "-b:v", "5M", outputFile);

        try {
            // 启动进程
            Process process = pb.start();

            // 使用独立线程读取标准输出和标准错误
            StreamReader errorReader = new StreamReader(process.getErrorStream());

            Thread errorThread = new Thread(errorReader);

            errorThread.start();

            // 等待进程结束并获取退出值
            int exitCode = process.waitFor();

            // 确保读取线程完成
            errorThread.join();

            // 计算耗时
            Duration duration = Duration.between(start, Instant.now());

            // 返回结果
            //return new Result(exitCode, duration.toMillis(), outputReader.getLog(), errorReader.getLog());
            return new VideoResult(exitCode, duration.toMillis(), null, errorReader.getLog());

        } catch (Exception e) {
            log.info(e.getMessage());
            // 如果发生异常，返回错误代码和耗时0
            return new VideoResult(-1, Duration.between(start, Instant.now()).toMillis(), "", e.getMessage());
        }
    }






    public static void main(String[] args) {
        // 示例调用
        String ffmpegPath = "ffmpeg.exe"; // 根据实际情况修改为绝对路径
        String inputPath = "C:\\Users\\10045\\Desktop\\huangruisheng\\necessary\\tduckUpload\\792d35123fde4d9790e43186e781d294.mp4";
        String startTime = "00:00:00"; // 开始时间点
        String endTime = "00:01:00"; // 结束时间点
        String outputPath = "C:\\Users\\10045\\Desktop\\huangruisheng\\necessary\\tduckUpload\\output.mp4";
        String outputPath2 = "C:\\Users\\10045\\Desktop\\huangruisheng\\necessary\\tduckUpload\\output2.mp4";
        StopWatch stopWatch1= StopWatch.create("test");
        stopWatch1.start();
        VideoResult result = cutVideoWithCuda(ffmpegPath, inputPath, startTime, endTime, outputPath);
        System.out.println("FFmpeg process exited with code " + result.getExitCode() +
                " and took " + result.getDurationMillis() + " milliseconds.");
        if (!result.getErrorLog().isEmpty()) {
            System.err.println("Errors occurred during video cutting:\n" + result.getErrorLog());
        }
        stopWatch1.stop();
        log.info("测试1： 开始时间: {},结束时间:{},地址:{},耗时:{}s", 0, 60, outputPath, stopWatch1.getTotalTimeSeconds());
        StopWatch stopWatch2 = StopWatch.create("test");
        stopWatch2.start();
        VideoUtils.clipVideo(inputPath, outputPath2, 0, 60);
        stopWatch2.stop();
        log.info("测试1： 开始时间: {},结束时间:{},地址:{},耗时:{}s", 0, 60, outputPath2, stopWatch2.getTotalTimeSeconds());
    }

}
