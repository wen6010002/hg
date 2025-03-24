package cn.szhg.videoanalysisweb.utils.video;

import cn.hutool.core.util.IdUtil;
import lombok.extern.slf4j.Slf4j;
import org.bytedeco.javacpp.avcodec;
import org.bytedeco.javacv.*;
import org.bytedeco.javacv.Frame;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.List;
import java.util.concurrent.*;
import java.util.stream.Collectors;

@Slf4j
public class VideoUtils {
    public static void fetchFrame(String videofile, String framefile) throws Exception {
        // 启用FFmpeg日志回调
        FFmpegLogCallback.set();
        fetchFrameByNumber(videofile, framefile, 1);

    }


    /**
     * 剪切单个视频片段
     *
     * @param inputPath  输入视频路径
     * @param outputPath 输出视频路径
     * @param startTime  开始时间（秒）
     * @param duration   时长（秒）
     */
    public static void clipVideo(String inputPath, String outputPath, double startTime, double duration) {
        try (FFmpegFrameGrabber grabber = new FFmpegFrameGrabber(inputPath)) {
            grabber.start();
            int width = grabber.getImageWidth();
            int height = grabber.getImageHeight();
            double frameRate = grabber.getFrameRate();

            // 计算起始帧和结束帧
            long startFrame = (long) (startTime * frameRate);
            long endFrame = startFrame + (long) (duration * frameRate);

            // 创建输出录制器
            FFmpegFrameRecorder recorder = new FFmpegFrameRecorder(outputPath, width, height);
            recorder.setVideoCodec(avcodec.AV_CODEC_ID_H264); // 使用H.264编码
            recorder.setFormat("mp4");
            recorder.setFrameRate(frameRate);
            recorder.start();

            Frame frame;
            long currentFrame = 0;

            // 跳过开始时间之前的帧
            while ((frame = grabber.grabFrame()) != null && currentFrame < startFrame) {
                currentFrame++;
            }

            // 开始记录帧
            while ((frame = grabber.grabFrame()) != null && currentFrame < endFrame) {
                if (frame.image != null) {
                    recorder.record(frame);
                    currentFrame++;
                }
            }

            recorder.stop();
            grabber.stop();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 拼接多个视频片段
     *
     * @param inputs     输入视频路径列表
     * @param outputPath 输出合并后的视频路径
     */
    public static void mergeVideos(String[] inputs, String outputPath) {
        try (FFmpegFrameGrabber grabber = new FFmpegFrameGrabber(inputs[0])) {
            grabber.start();

            int width = grabber.getImageWidth();
            int height = grabber.getImageHeight();
            double frameRate = grabber.getFrameRate();

            try (FFmpegFrameRecorder recorder = new FFmpegFrameRecorder(outputPath, width, height)) {
                recorder.setVideoCodec(avcodec.AV_CODEC_ID_H264);
                recorder.setFormat("mp4");
                recorder.setFrameRate(frameRate);
                //recorder.setPixelFormat(avutil.AV_PIX_FMT_YUV420P); // 设置像素格式
                recorder.start();

                for (String input : inputs) {
                    try (FFmpegFrameGrabber currentGrabber = new FFmpegFrameGrabber(input)) {
                        currentGrabber.start();
                        Frame frame;
                        while ((frame = currentGrabber.grabFrame()) != null) {
                            if (frame.image != null) {
                                recorder.record(frame);
                            }
                        }
                        currentGrabber.stop();
                    }
                }

                recorder.stop();
            } catch (Exception e) {
                e.printStackTrace();
            }

            grabber.stop();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /**
     * @param videoFile 视频路径
     * @param framefile 截取帧图片保存路径
     * @param number    截取第多少帧
     * @throws Exception
     */
    public static void fetchFrameByNumber(String videoFile, String framefile, Integer number) throws Exception {
        File targetFile = new File(framefile);

        try (FFmpegFrameGrabber ff = new FFmpegFrameGrabber(videoFile)) {
            ff.start();

            int length = ff.getLengthInFrames();
            System.out.println("视频总帧数: " + length);

            if (number >= length) {
                throw new IllegalArgumentException("指定的帧号超出视频长度");
            }

            Frame f = null;
            int i = 0;

            // 跳过不需要的帧
            while (i <= number && (f = ff.grabFrame()) != null) {
                if (f.image != null) {
                    i++;
                }
            }

            if (f == null || f.image == null) {
                throw new IOException("未能获取到第 " + number + " 帧");
            }


            // 获取原始图像尺寸
            int owidth = f.imageWidth;
            int oheight = f.imageHeight;

            // 计算目标尺寸
            int width = 800;
            int height = (int) (((double) width / owidth) * oheight);


            // 转换 Frame 到 BufferedImage
            Java2DFrameConverter converter = new Java2DFrameConverter();
            BufferedImage fetchedImage = converter.getBufferedImage(f);

            // 创建新的 BufferedImage 并绘制缩放后的图像
            BufferedImage bi = new BufferedImage(width, height, BufferedImage.TYPE_3BYTE_BGR);
            Graphics2D g2d = bi.createGraphics();
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g2d.drawImage(fetchedImage.getScaledInstance(width, height, Image.SCALE_SMOOTH), 0, 0, null);
            g2d.dispose();

            // 保存图像
            ImageIO.write(bi, "jpg", targetFile);

            System.out.println("成功提取并保存第 " + number + " 帧到 " + framefile);

        } catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }

    /**
     * 将对应视频的帧数存入相应的文件中
     */
    private static String saveFrame(File dir, Frame f) throws IOException {
        // 获取原始图像尺寸s
        int owidth = f.imageWidth;
        int oheight = f.imageHeight;

        // 计算目标尺寸
        int width = 800;
        int height = (int) (((double) width / owidth) * oheight);


        // 转换 Frame 到 BufferedImage
        Java2DFrameConverter converter = new Java2DFrameConverter();
        BufferedImage fetchedImage = converter.getBufferedImage(f);

        // 创建新的 BufferedImage 并绘制缩放后的图像
        BufferedImage bi = new BufferedImage(width, height, BufferedImage.TYPE_3BYTE_BGR);
        Graphics2D g2d = bi.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.drawImage(fetchedImage.getScaledInstance(width, height, Image.SCALE_SMOOTH), 0, 0, null);
        g2d.dispose();
        //生成文件名
        String fileName = IdUtil.simpleUUID() + cn.hutool.core.util.CharUtil.DOT + "jpg";
        File targetFile = new File(dir, fileName);
        // 保存图像
        ImageIO.write(bi, "jpg", targetFile);

        return targetFile.getAbsolutePath();
    }

    public static class FetchFrameByNumberTask implements Runnable {

        private final int number;

        private final File dir;
        private final Frame frame;

        private ConcurrentHashMap<Integer, String> frameMap;

        public FetchFrameByNumberTask(int number, Frame f, File dir, ConcurrentHashMap<Integer, String> frameMap) {
            this.number = number;
            this.frame = f;
            this.frameMap = frameMap;
            this.dir = dir;
        }
        @Override
        public void run() {
            try {
                log.info("当前帧:{}", number);
                //获取帧图片
                String fameFilePath = saveFrame(dir, frame);
                //下一帧
                frameMap.put(number, fameFilePath);
                log.info("成功提取并保存第 " + number + " 帧到 " + fameFilePath);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
    /**
     * 根据帧号提取视频帧
     *
     * @param videofile 视频文件路径
     * @param nums      帧号集合
     * @return
     */
    public static HashMap<Integer, String> fetchFrameByNumbers(String videofile, String frameDir, Set<Integer> nums) throws IOException {

        //创建文件夹
        File dir = new File(frameDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        // 帧与文件名映射
        ConcurrentHashMap<Integer, String> frameMap = new ConcurrentHashMap<>();

        if (nums.isEmpty()) {
            return new HashMap<>(frameMap);
        }
        int max= nums.stream().max(Integer::compareTo).get();
        log.info("处理视频帧: {}", nums);
        Stack<Integer> notFind = new Stack<>();
        try (FFmpegFrameGrabber ff = new FFmpegFrameGrabber(videofile)) {
            ff.start();

            int length = ff.getLengthInFrames();
            log.info("视频总帧数: " + length);
            Frame f = null;
            int i = 0;
//            ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor(); // 使用虚拟线程池
//            CompletionService<Void> completionService = new ExecutorCompletionService<>(executor);
//
            //获取当前帧
            for (; i < length && (i<=max || !notFind.empty()); i++) {
                f = ff.grabFrame();
                // 如果当前帧是目标帧，或者存在还未发现的帧则保存图片并记录下一帧
                if (nums.contains(i) || !notFind.empty()) {
                    //判断当前帧是否为空
                    if ( f == null || f.image == null) {
                        //当前帧为空，则记录当前帧，并继续循环
                        if(nums.contains(i)) {
                            log.error("未能获取到第 " + i + " 帧");
                            notFind.push(i);
                        }
                        continue;
                    }

                    //记录当前帧
                    if (nums.contains(i)) {
                        log.info("当前帧:{}", i);
                        //获取帧图片
                        String fameFilePath = saveFrame(dir, f.clone());
                        //下一帧
                        frameMap.put(i, fameFilePath);
                        log.info("成功提取并保存第 " + i + " 帧到 " + fameFilePath);
                    }
                    if (!notFind.empty()) {
                        Integer notFindNumber = notFind.pop();
                        //获取帧图片
                        String fameFilePath = saveFrame(dir, f.clone());
                        frameMap.put(notFindNumber, fameFilePath);
                        log.info("未发现第" + notFindNumber + " 帧,使用第" + i + "进行替换，保存地址为:" + fameFilePath);
                    }
                }

            }
            // 等待所有任务完成
//            for (int j = 0; j < nums.size(); j++) {
//                try {
//                    completionService.take().get(); // 这里假设每个任务都会成功完成，实际应用中应该处理可能抛出的异常
//                }catch (InterruptedException | ExecutionException e){
//                    e.printStackTrace();
//                }
//            }
//
//            executor.shutdown();
            return new HashMap<>(frameMap);

        } catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }


    /**
     * 获取视频时长（以秒为单位）
     *
     * @param videoFilePath 视频文件路径
     * @return 视频时长（秒）
     * @throws Exception 如果无法获取视频时长，则抛出异常
     */
    public static double getVideoDuration(String videoFilePath) throws Exception {
        FFmpegFrameGrabber frameGrabber = new FFmpegFrameGrabber(videoFilePath);
        frameGrabber.start();

        double duration = frameGrabber.getLengthInTime() / 1000000.0; // 转换为秒

        frameGrabber.stop();

        return duration;
    }

    /**
     * 将秒格式化为小时:分钟:秒的字符串形式
     *
     * @param seconds 总秒数
     * @return 格式化后的时长字符串
     */
    public static String formatDuration(double seconds) {
        int hours = (int) (seconds / 3600);
        int minutes = (int) ((seconds % 3600) / 60);
        int secs = (int) (seconds % 60);

        return String.format("%02d:%02d:%02d", hours, minutes, secs);
    }

    // 主方法测试
    public static void main(String[] args) {
        try {
            // 剪切视频1（从5秒开始，持续10秒）
            clipVideo("C:\\Users\\10045\\IdeaProjects\\szhg-new-system\\video-analysis-web\\src\\main\\resources\\44.mp4", "C:\\Users\\10045\\IdeaProjects\\szhg-new-system\\video-analysis-web\\src\\main\\resources\\temp1.mp4", 8, 10);
            // 剪切视频2（从2秒开始，持续15秒）
            clipVideo("C:\\Users\\10045\\IdeaProjects\\szhg-new-system\\video-analysis-web\\src\\main\\resources\\44.mp4", "C:\\Users\\10045\\IdeaProjects\\szhg-new-system\\video-analysis-web\\src\\main\\resources\\temp2.mp4", 0, 2);

            // 合并剪切后的视频
            mergeVideos(new String[]{"C:\\Users\\10045\\IdeaProjects\\szhg-new-system\\video-analysis-web\\src\\main\\resources\\temp1.mp4", "C:\\Users\\10045\\IdeaProjects\\szhg-new-system\\video-analysis-web\\src\\main\\resources\\temp2.mp4"}, "C:\\Users\\10045\\IdeaProjects\\szhg-new-system\\video-analysis-web\\src\\main\\resources\\out.mp4");

            System.out.println("处理完成！");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
