package cn.szhg.videoanalysisweb.ocr;

import com.benjaminwan.ocrlibrary.OcrResult;
import io.github.mymonstercat.Model;
import io.github.mymonstercat.ocr.InferenceEngine;
import lombok.Data;
import org.bytedeco.javacv.FFmpegFrameGrabber;
import org.bytedeco.javacv.Frame;
import org.bytedeco.javacv.FrameGrabber;
import org.bytedeco.javacv.Java2DFrameConverter;
import org.springframework.stereotype.Component;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class TextIdentify {
    private static final String DATE_PATTERN = "^\\d{4}-(0[1-9]|1[012])-(0[1-9]|[12]\\d|3[01])$";
    private static final String DATE_PATTERN_2 = "^\\d{4}年(0[1-9]|1[012])月(0[1-9]|[12]\\d|3[01])日$";
    private static final String TIME_PATTERN = "^\\d{2}:\\d{2}:\\d{2}$";

    public static String ocrAnalysisTest(String videoPath, Double[] rectangleRange, Integer skip, Integer frameIndex) throws IOException {
        StringBuilder resultBuilder = new StringBuilder(); // 使用StringBuilder来累积结果

        // 初始化 InferenceEngine 实例并指定模型
        InferenceEngine engine = InferenceEngine.getInstance(Model.ONNX_PPOCR_V4);

        // 创建 FrameGrabber 对象
        FFmpegFrameGrabber grabber = new FFmpegFrameGrabber(videoPath);
        grabber.start();
        int frameCount = grabber.getLengthInFrames();
        Java2DFrameConverter converter = new Java2DFrameConverter();

        // 确保 frameIndex 不超过视频总帧数
        if (frameIndex > frameCount) {
            frameIndex = frameCount;
        }

        for (int i = 0; i < frameIndex; i++) {
            // 跳帧：每skip帧处理一次
            if (i % skip != 0) {
                grabber.grabImage(); // 抓取但不处理
                continue;
            }
            Frame frame = grabber.grabImage();
            if (frame == null || frame.image == null) {
                continue;
            }
            // 将 Frame 转换为 BufferedImage
            BufferedImage originalImage = converter.convert(frame);
            // 获取图像的实际宽度和高度
            int width = originalImage.getWidth();
            int height = originalImage.getHeight();
            // 计算感兴趣区域（ROI）
            Rectangle roi;
            if (rectangleRange != null && rectangleRange.length == 4) {
                roi = new Rectangle((int) Double.parseDouble(String.valueOf(rectangleRange[0])), (int) (rectangleRange[1] * height), (int) (rectangleRange[2] * width), (int) (rectangleRange[3] * height));
            } else {
                roi = new Rectangle(0, (int) (0.87 * height), (int) (0.65 * width), (int) (0.09 * height));
            }
            // 提取感兴趣区域
            BufferedImage roiImage = originalImage.getSubimage(roi.x, roi.y, roi.width, roi.height);
            // 将当前帧保存到临时文件
            File tempFile = File.createTempFile("temp", ".png");
            ImageIO.write(roiImage, "png", tempFile);

            // 运行 OCR 并获取结果
            OcrResult ocrResult = engine.runOcr(tempFile.getAbsolutePath());
            if (ocrResult != null && ocrResult.getStrRes() != null) {
                String recognizedText = ocrResult.getStrRes().trim();
                System.out.println("OCR Result: " + recognizedText);
                resultBuilder.append(recognizedText).append("\n"); // 累积结果
            }

            // 删除临时文件
            tempFile.delete();
        }

        // 停止 FrameGrabber
        grabber.stop();
        return resultBuilder.toString(); // 返回累积的结果
    }

    /**
     * 尝试获取字符串中的前8位数然后拼接成yyyy-MM-dd的格式,排除非数字的格式，
     * 否则返回原字符串
     */
    public static String tryGetDateString(String str) {
        if (str == null || str.length() < 8) {
            return str;
        }
        //获取字符串中的前8个数字
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (Character.isDigit(c)) {
                sb.append(c);
            }
            if (sb.length() == 8) {
                break;
            }
        }
        String dateStr = sb.toString();
        if (dateStr.length() == 8) {
            // 将前8位数字转换为日期格式
            return dateStr.substring(0, 4) + "-" + dateStr.substring(4, 6) + "-" + dateStr.substring(6);
        } else {
            return str;
        }
    }

    /**
     * 尝试获取字符串中的前6位数然后拼接成HH:mm:ss的格式,排除非数字的格式
     * 否则返回原字符串
     */
    public static String tryGetTimeString(String str) {
        if (str == null || str.length() < 6) {
            return str;
        }
        //获取字符串中的前6个数字
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (Character.isDigit(c)) {
                sb.append(c);
            }
            if (sb.length() == 6) {
                break;
            }
        }
        String timeStr = sb.toString();
        if (timeStr.length() == 6) {
            return timeStr.substring(0, 2) + ":" + timeStr.substring(2, 4) + ":" + timeStr.substring(4);
        } else {
            return str;
        }
    }

    public static boolean isValidDate(String date) {
        if (date == null || date.isEmpty()) {
            return false;
        }
        Pattern pattern = Pattern.compile(DATE_PATTERN);
        Matcher matcher = pattern.matcher(date);

        return matcher.matches();
    }

    public static boolean isValidTime(String time) {
        if (time == null || time.isEmpty()) {
            return false;
        }
        Pattern pattern = Pattern.compile(TIME_PATTERN);
        Matcher matcher = pattern.matcher(time);
        return matcher.matches();
    }

    public static boolean isValidLocation(String location) {
        if (location == null || location.isEmpty()) {
            return false;
        }
        return location.length() > 5;
    }

    public static String getOcrResult(BufferedImage originalImage, Rectangle roi, InferenceEngine engine) {
        // 将当前帧保存到临时文件
        File tempFile = null;
        try {
            // 提取感兴趣区域
            BufferedImage roiImage = originalImage.getSubimage(roi.x, roi.y, roi.width, roi.height);
            tempFile = File.createTempFile("temp", ".png");
            ImageIO.write(roiImage, "png", tempFile);

            // 运行 OCR 并获取结果
            OcrResult ocrResult = engine.runOcr(tempFile.getAbsolutePath());
            if (ocrResult != null && ocrResult.getStrRes() != null) {
                return ocrResult.getStrRes().trim();
            } else {
                return "";
            }
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        } finally {
            if (tempFile != null) {
                // 删除临时文件
                tempFile.delete();
            }

        }

    }

    @Data
    public static class OrcResult {
        private Integer frameNum;
        private String result;
    }

    /**
     * 识别视频中的日期和时间
     *
     * @param videoPath  视频路径
     * @param skip       跳帧间隔
     * @param frameIndex 处理帧的索引
     * @param dateRange  日期范围
     * @param timeRange  时间范围
     * @return [0]->帧数，[1]->日期和时间字符串
     * @throws IOException IO异常
     */
    public static OrcResult ocrAnalysisDateTime(String videoPath, Integer skip, Integer frameIndex, Double[] dateRange, Double[] timeRange) throws IOException {
        OrcResult orcResult = new OrcResult();
        // 初始化 InferenceEngine 实例并指定模型
        InferenceEngine engine = InferenceEngine.getInstance(Model.ONNX_PPOCR_V4);

        // 创建 FrameGrabber 对象
        FFmpegFrameGrabber grabber = new FFmpegFrameGrabber(videoPath);
        grabber.start();
        int frameCount = grabber.getLengthInFrames();
        Java2DFrameConverter converter = new Java2DFrameConverter();

        // 确保 frameIndex 不超过视频总帧数
        if (frameIndex > frameCount) {
            frameIndex = frameCount;
        }

        for (int i = 0; i < frameIndex; i++) {
            // 跳帧：每skip帧处理一次
            if (i % skip != 0) {
                grabber.grabImage(); // 抓取但不处理
                continue;
            }
            Frame frame = grabber.grabImage();
            if (frame == null || frame.image == null) {
                continue;
            }
            // 将 Frame 转换为 BufferedImage
            BufferedImage originalImage = converter.convert(frame);
            // 获取图像的实际宽度和高度
            int width = originalImage.getWidth();
            int height = originalImage.getHeight();
            // 计算感兴趣区域（ROI）
            //初始化日期、时间、位置的Rectangle
            Rectangle timeRectangle = new Rectangle((int) (timeRange[0] * width), (int) (timeRange[1] * height), (int) (timeRange[2] * width), (int) (timeRange[3] * height));
            Rectangle dateRectangle = new Rectangle((int) (dateRange[0] * width), (int) (dateRange[1] * height), (int) (dateRange[2] * width), (int) (dateRange[3] * height));

            String dateStr = tryGetDateString(getOcrResult(originalImage, dateRectangle, engine));
            String timeStr = tryGetTimeString(getOcrResult(originalImage, timeRectangle, engine));
            System.out.println("日期：" + dateStr + " 时间：" + timeStr);
            if (isValidDate(dateStr) && isValidTime(timeStr)) {
                //返回帧数、时间、地点
                orcResult.setFrameNum(i);
                orcResult.setResult(dateStr + " " + timeStr);
                break;
            }
        }

        // 停止 FrameGrabber
        grabber.stop();
        return orcResult; // 返回累积的结果
    }

    public static OrcResult ocrAnalysisLocation(String videoPath, Integer skip, Integer frameIndex, Double[] locationRange) throws FrameGrabber.Exception {
        OrcResult orcResult = new OrcResult();
        // 初始化 InferenceEngine 实例并指定模型
        InferenceEngine engine = InferenceEngine.getInstance(Model.ONNX_PPOCR_V4);

        // 创建 FrameGrabber 对象
        FFmpegFrameGrabber grabber = new FFmpegFrameGrabber(videoPath);
        grabber.start();
        int frameCount = grabber.getLengthInFrames();
        Java2DFrameConverter converter = new Java2DFrameConverter();

        // 确保 frameIndex 不超过视频总帧数
        if (frameIndex > frameCount) {
            frameIndex = frameCount;
        }

        String locationStr = "";
        for (int i = 0; i < frameIndex; i++) {
            // 跳帧：每skip帧处理一次
            if (i % skip != 0) {
                grabber.grabImage(); // 抓取但不处理
                continue;
            }
            Frame frame = grabber.grabImage();
            if (frame == null || frame.image == null) {
                continue;
            }
            // 将 Frame 转换为 BufferedImage
            BufferedImage originalImage = converter.convert(frame);
            // 获取图像的实际宽度和高度
            int width = originalImage.getWidth();
            int height = originalImage.getHeight();
            // 计算感兴趣区域（ROI）
            //初始化位置的Rectangle
            Rectangle locationRectangle = new Rectangle((int) (locationRange[0] * width), (int) (locationRange[1] * height), (int) (locationRange[2] * width), (int) (locationRange[3] * height));

            String result = getOcrResult(originalImage, locationRectangle, engine);
            //选择长度最大的字符串
            locationStr = result.length() > locationStr.length() ? result : locationStr;
            System.out.println("地点：" + locationStr);

            if (isValidLocation(locationStr)) {
                //地点
                orcResult.setFrameNum(i);
                orcResult.setResult(locationStr);
                break;
            }
        }

        // 停止 FrameGrabber
        grabber.stop();
        return orcResult; // 返回累积的结果
    }
}
