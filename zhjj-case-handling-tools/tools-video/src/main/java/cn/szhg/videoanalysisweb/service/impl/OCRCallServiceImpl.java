package cn.szhg.videoanalysisweb.service.impl;

import ai.onnxruntime.OrtException;
import cn.hutool.core.date.StopWatch;
import cn.hutool.core.util.IdUtil;
import cn.szhg.videoanalysisweb.constant.CaseIdentifyType;
import cn.szhg.videoanalysisweb.constant.VideoBoxTypeConstants;
import cn.szhg.videoanalysisweb.entity.TreasureCaseEntity;
import cn.szhg.videoanalysisweb.ocr.TextIdentify;
import cn.szhg.videoanalysisweb.service.*;
import cn.szhg.videoanalysisweb.yolo.YoloV8;
import cn.szhg.videoanalysisweb.yolo.domain.Onnx;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;


import cn.szhg.videoanalysisweb.constant.CommonConstants;
import cn.szhg.videoanalysisweb.entity.LegaVideoClipEntity;
import cn.szhg.videoanalysisweb.entity.TreasureVideoEntity;
import cn.szhg.videoanalysisweb.utils.CharUtil;
import cn.szhg.videoanalysisweb.utils.DateTimeValidator;
import cn.szhg.videoanalysisweb.utils.LM;
import cn.szhg.videoanalysisweb.utils.video.VideoUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.bytedeco.javacv.FrameGrabber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static cn.szhg.videoanalysisweb.constant.VideoPathOrDirConstants.IMAGE_DIR;
import static cn.szhg.videoanalysisweb.constant.VideoPathOrDirConstants.URL_PATH;
import static cn.szhg.videoanalysisweb.enums.TreasureVideoStatusEnum.*;


@Slf4j
@Service
@RequiredArgsConstructor
public class OCRCallServiceImpl implements OCRCallService {


    private final LegaVideoClipService legaVideoClipService;

    private final TreasureVideoService treasureVideoService;

    private final IVideoBoxService videoBoxService;

    private final TreasureCaseService treasureCaseService;

    private static final int DETECT_PLATE_SKIP = 25;          // 抽帧
    private static final int DETECT_TIME_THRESH = 25;         // 时间识别阈值
    public static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");


    @Value("${video.metrics.nms-thresh:0.7}")
    private Double NMS_THRESH;              // 筛选车牌的非极大值抑制
    @Value("${video.metrics.frame-thresh:30}")
    private Integer FRAME_THRESH;               // 筛选车牌出现的时间长度(帧数间隔)
    @Value("${video.metrics.confidence-thresh:0.6}")
    public Double CONFIDENCE_THRESH;       // 筛选车牌置信度

    @Value("${video.box.date-rate:0.4011}")
    private Double videoBoxDateRate;

    @Value("${video.box.time-rate}")
    private Double videoBoxTimeRate;


    public void analysisVideo(TreasureVideoEntity videoEntity) {
        String id = videoEntity.getId();
        //获取基本信息
        // 帧率
        double vFrameRate = Double.parseDouble(videoEntity.getFrameRate());
        // 总的帧数
        int vFrameCount = Integer.parseInt(videoEntity.getFrameCount());
        // 视频路径
        String videoPath = videoEntity.getFilePath();

        TreasureCaseEntity caseEntity = treasureCaseService.getById(videoEntity.getCaseId());

        List<LegaVideoClipEntity> plates = new ArrayList<>();
        if (CaseIdentifyType.PLATE.getType().equals(caseEntity.getIdentifyType())) {
            plates = analysisVideoForPlate(videoEntity, caseEntity);
        }else if(CaseIdentifyType.SEAL.getType().equals(caseEntity.getIdentifyType())){
            plates = analysisVideoForSeal(videoEntity, caseEntity);
        }

        if (!plates.isEmpty()) {
            legaVideoClipService.saveBatch(plates);
        }
        // 8. 更新视频状态为识别完成

        // 将视频状态改为推理完成
        LambdaUpdateWrapper<TreasureVideoEntity> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(TreasureVideoEntity::getId, id).set(TreasureVideoEntity::getStatus, VIDEO_RESULT_SUCCESS.getCode());
        treasureVideoService.update(updateWrapper);

        // 9.生成剪切视频
        legaVideoClipService.saveMergeVideoByVideoId(id);
    }

    /**
     * 识别视频中的车牌
     *
     * @param videoEntity 视频信息
     * @return
     */
    public List<LegaVideoClipEntity> analysisVideoForPlate(TreasureVideoEntity videoEntity, TreasureCaseEntity caseEntity) {
        //获取基本信息
        // 帧率
        double vFrameRate = Double.parseDouble(videoEntity.getFrameRate());
        // 总的帧数
        int vFrameCount = Integer.parseInt(videoEntity.getFrameCount());
        // 视频路径
        String videoPath = videoEntity.getFilePath();

        // 1. 获取视频框识别位置
        //获取车牌框位置信息
        String id = videoEntity.getId();
        String[] datetimeLoc = videoBoxService.getDataLoc(id, VideoBoxTypeConstants.DATE_TIME);
        String[] coordLoc = videoBoxService.getDataLoc(id, VideoBoxTypeConstants.LOCATION);
        // 2.进行时间识别和地点识别
        //第一次出现的正确时间的帧
        int correctFrame = 0;
        //第一次出现的正确的时间
        String correctDateTime = "";

        try {
            TextIdentify.OrcResult datetimeResult = this.getDateTimeByTextIdentify(videoPath, DETECT_PLATE_SKIP, vFrameCount, datetimeLoc);
            correctFrame = datetimeResult.getFrameNum();
            correctDateTime = datetimeResult.getResult();
        } catch (Exception e) {
        }
        //第一次出现的正确的地点
        String correctLocation = "";
        try {
            TextIdentify.OrcResult locationResult = this.getLocationByTextIdentify(videoPath, DETECT_PLATE_SKIP, vFrameCount, coordLoc);
            correctLocation = locationResult.getResult();
        } catch (Exception e) {

        }
        // 3. 进行车牌识别
        // 开始推理
        LM mylm = new LM();
        int speed = caseEntity.getSpeed() == null ? DETECT_PLATE_SKIP : caseEntity.getSpeed();
        List<LegaVideoClipEntity> cliplist = this.getPlatesByORCCall(videoPath, mylm, speed, (int) vFrameRate);

        // 4. 过滤车牌数据

        // 使用过滤器链来过滤车牌数据
        cliplist = filterPlates(cliplist, CONFIDENCE_THRESH, FRAME_THRESH);
        // 5.合并数据
        List<LegaVideoClipEntity> plates = mergerPlatesWithDateTimeAndLoc(cliplist, correctFrame, correctDateTime, correctLocation, (int) vFrameRate);

        if (!plates.isEmpty()) {
            // 6.生成帧对应的图片
            plates = generateFrameURL(videoEntity, plates);
        }
        // 7. 设置车牌数据
        for (int i = 0; i < plates.size(); i++) {
            LegaVideoClipEntity plate = plates.get(i);
            plate.setVideoId(videoEntity.getId()).setCaseId(videoEntity.getCaseId());
        }
        return plates;
    }


    public List<LegaVideoClipEntity> analysisVideoForSeal(TreasureVideoEntity videoEntity, TreasureCaseEntity caseEntity) {
        //获取基本信息
        // 帧率
        double vFrameRate = Double.parseDouble(videoEntity.getFrameRate());
        // 总的帧数
        int vFrameCount = Integer.parseInt(videoEntity.getFrameCount());
        // 视频路径
        String videoPath = videoEntity.getFilePath();

        // 1. 获取视频框识别位置
        //获取车牌框位置信息
        String id = videoEntity.getId();
        int skipFrame = caseEntity.getSpeed() == null ? DETECT_PLATE_SKIP : caseEntity.getSpeed();
//        try {
////            yoloV8.readVideo(videoPath, skipFrame);
//        } catch (OrtException e) {
//            throw new RuntimeException(e);
//        }
        return new ArrayList<>();
    }
    /**
     * 识别视频中的时间
     *
     * @param videoPath
     * @param skipFrame
     * @param frameCount
     * @param dateTimeLoc
     * @return
     * @throws IOException
     */
    private TextIdentify.OrcResult getDateTimeByTextIdentify(String videoPath, int skipFrame, int frameCount, String[] dateTimeLoc) throws IOException {

        // 分割识别结果
        //区分dateLoc和 timeLoc的宽度占比
        double dateRate = videoBoxDateRate, timeRate = videoBoxTimeRate;
        //分割获取日期和时间
        //修改宽度
        String[] dateLoc = Arrays.copyOf(dateTimeLoc, dateTimeLoc.length);
        dateLoc[2] = "" + Double.parseDouble(dateTimeLoc[2]) * dateRate;

        //修改x轴
        String[] timeLoc = Arrays.copyOf(dateTimeLoc, dateTimeLoc.length);
        timeLoc[0] = "" + (Double.parseDouble(dateTimeLoc[0]) + Double.parseDouble(dateTimeLoc[2]) * (1 - timeRate));
        timeLoc[2] = "" + Double.parseDouble(dateTimeLoc[2]) * timeRate;

        //获取推理结果
        StopWatch watch1 = new StopWatch();
        watch1.start();
        log.info("日期：{}", dateLoc);
        log.info("时间：{}", timeLoc);
        TextIdentify.OrcResult result = TextIdentify.ocrAnalysisDateTime(videoPath, skipFrame, frameCount, Arrays.stream(dateLoc).map(Double::parseDouble).toArray(Double[]::new), Arrays.stream(timeLoc).map(Double::parseDouble).toArray(Double[]::new));
        watch1.stop();
        log.info("帧数，时间，{},\n耗时:{}s", result, watch1.getTotalTimeSeconds());
        return result;
    }

    private TextIdentify.OrcResult getLocationByTextIdentify(String videoPath, int skipFrame, int frameCount, String[] coordLoc) throws FrameGrabber.Exception {
        //获取推理结果
        StopWatch watch1 = new StopWatch();
        watch1.start();
        log.info("地点：{}", coordLoc);
        TextIdentify.OrcResult result = TextIdentify.ocrAnalysisLocation(videoPath, skipFrame, frameCount, Arrays.stream(coordLoc).map(Double::parseDouble).toArray(Double[]::new));
        watch1.stop();
        log.info("帧数，地点，{},\n耗时:{}s", result, watch1.getTotalTimeSeconds());
        return result;
    }

    private List<LegaVideoClipEntity> getPlatesByORCCall(String videoPath, LM mylm, int skipFrame, int frameRate) {
        StopWatch watch = new StopWatch();
        watch.start();
        String platesResult = mylm.analysisPlate(videoPath, String.valueOf(skipFrame));
        watch.stop();
        String[] platesStr = platesResult.split(";");
        log.info("车牌识别结果如下：耗时{}s", watch.getTotalTimeSeconds());
        for (String s : platesStr) {
            System.out.println(s);
        }
        //过滤掉置信度低的车牌信息
        return Arrays.stream(platesStr).filter(plate -> plate != null && !plate.isEmpty()).map(plateResult -> {
            String[] info = plateResult.split(",");
            if (info.length < 14) {
                log.warn("车牌信息不完整: {}", plateResult);
                return null;
            }

            // 创建 LegaVideoClipEntity 对象并设置属性
            return new LegaVideoClipEntity().setStartFrame(info[0]).setEndFrame(info[1]).setPlate(info[2]).setConfidence(info[3]).setColor(info[4]).setLabel(info[5]).setPoint1_x(info[6]).setPoint1_y(info[7]).setPoint2_x(info[8]).setPoint2_y(info[8]).setPoint3_x(info[10]).setPoint3_y(info[11]).setPoint4_x(info[12]).setPoint4_y(info[13]);
        }).collect(Collectors.toCollection(ArrayList::new));
    }

    /**
     * 车牌信息过滤规则
     *
     * @param plates
     * @param confidenceThresh
     * @param frameThresh
     * @return
     */
    public List<LegaVideoClipEntity> filterPlates(List<LegaVideoClipEntity> plates, double confidenceThresh, double frameThresh) {
        return plates.stream().filter(Objects::nonNull)
                // 过滤掉置信度低的车牌信息
                .filter(plate -> Double.parseDouble(plate.getConfidence()) >= confidenceThresh)
                // 过滤掉出现时间少的车牌信息
                .filter(plate -> Integer.parseInt(plate.getEndFrame()) - Integer.parseInt(plate.getStartFrame()) >= frameThresh)
                // 过滤调掉不符合规则的车牌信息
                .filter(plate -> {
                    // 数据筛选逻辑
                    // 筛选 1.粤Z只能是黑色，不符合的去掉。2.中文开头的话只能是粤开头，中文结束的话只能是港或澳结尾。3.结尾是中文，开头只能是粤 4. 如果位置几乎相同 则取置信度最高的
                    // 1.  videoClip的color属性是黑色 与 plate只能是"粤Z"开头 必须同时满足才能 save
                    if (plate.getColor().equals("黑色") || plate.getPlate().startsWith("粤Z")) {
                        if (!(plate.getColor().equals("黑色") && plate.getPlate().startsWith("粤Z") && plate.getPlate().length() == 7 && (plate.getPlate().endsWith("港") || plate.getPlate().endsWith("澳")))) {
                            log.info("问题数据筛选出");
                            log.info(plate.toString());
                            return false;
                        }
                    }
                    return true;
                })
                // 处理是港牌还是内地牌
                .map(plate -> {
                    if (!plate.getPlate().startsWith("粤")) {
                        plate.setPlateForeign(plate.getPlate());
                        plate.setPlate("");
                    }
                    return plate;
                }).collect(Collectors.toCollection(ArrayList::new));
    }

    /**
     * 合并车牌信息，设置时间和地点
     *
     * @param plates          车牌信息
     * @param correctFrame    出现第一个合法地点的帧数
     * @param correctDateTime 第一个合法地点
     * @param correctLocation 地点
     * @param frameRate       帧率
     * @return 合并后的车牌信息
     */
    private List<LegaVideoClipEntity> mergerPlatesWithDateTimeAndLoc(List<LegaVideoClipEntity> plates, int correctFrame, String correctDateTime, String correctLocation, int frameRate) {
        // 设置设置时间和地点的默认值
        correctDateTime = StringUtils.isBlank(correctDateTime) ? "无" : correctDateTime;
        correctLocation = StringUtils.isBlank(correctLocation) ? "无" : correctLocation;
        //未发现正确的时间，设置默认值
        if (!DateTimeValidator.isValidDateTime(correctDateTime)) {
            for (int i = 0; i < plates.size(); i++) {
                LegaVideoClipEntity clip = plates.get(i);
                clip.setStartTime(correctDateTime);
                clip.setEndTime(correctDateTime);
            }
        }
        //发现正确的时间，设置时间
        else {
            LocalDateTime dateTime = LocalDateTime.parse(correctDateTime, formatter);
            for (int i = 0; i < plates.size(); i++) {
                LegaVideoClipEntity clip = plates.get(i);
                clip.setStartTime(dateTime.plusSeconds((Integer.parseInt(clip.getStartFrame()) - correctFrame) / frameRate).format(formatter));
                clip.setEndTime(dateTime.plusSeconds((Integer.parseInt(clip.getEndFrame()) - correctFrame) / frameRate).format(formatter));
            }
        }
        //重新设置帧和地点
        for (int i = 0; i < plates.size(); i++) {
            LegaVideoClipEntity clip = plates.get(i);
            clip.setStartFrame(DateTimeValidator.secondsConvertToTime(Integer.parseInt(plates.get(i).getStartFrame()) / frameRate));
            clip.setEndFrame(DateTimeValidator.secondsConvertToTime(Integer.parseInt(plates.get(i).getEndFrame()) / frameRate));
            clip.setLocation(correctLocation);
        }

        return plates;
    }

    /**
     * 根据帧数生成图片URL,返回帧数对应的图片URL
     *
     * @param videoEntity 视频信息
     * @param plates      车牌信息
     */
    public List<LegaVideoClipEntity> generateFrameURL(TreasureVideoEntity videoEntity, List<LegaVideoClipEntity> plates) {
        // 获取视频进出对应的图片
        double frameRate = Double.parseDouble(videoEntity.getFrameRate());
        //获取所有视频的开始帧和结束帧
        Set<Integer> frames = plates.stream().map(plate -> List.of((int) (DateTimeValidator.convertToSeconds(plate.getStartFrame()) * frameRate), (int) (DateTimeValidator.convertToSeconds(plate.getEndFrame()) * frameRate))).flatMap(List::stream).collect(Collectors.toSet());
        // 处理视频帧图片
        Map<Integer, String> frameToPathMap = new HashMap<>();
        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        try {

            frameToPathMap = VideoUtils.fetchFrameByNumbers(videoEntity.getFilePath(), IMAGE_DIR, frames);

        } catch (Exception e) {
            log.error("获取帧图片时发生异常", e);
            e.printStackTrace();
        }
        stopWatch.stop();
        log.info("获取帧图片耗时：{}", stopWatch.getLastTaskTimeMillis());
        // 将帧数对应的图片URL添加到视频帧信息中
        for (int i = 0; i < plates.size(); i++) {
            LegaVideoClipEntity videoClip = plates.get(i);
            // 获取图片URL
            String startImageUrl = frameToPathMap.get((int) (DateTimeValidator.convertToSeconds(videoClip.getStartFrame()) * frameRate));
            String endImageUrl = frameToPathMap.get((int) (DateTimeValidator.convertToSeconds(videoClip.getEndFrame()) * frameRate));

            // 构造文件访问路径
            if (startImageUrl != null) {
                String[] startSplit = startImageUrl.split("/");
                String startPath = URL_PATH + startSplit[startSplit.length - 1];
                videoClip.setStartFrameUrl(startPath);
            } else {
                videoClip.setStartFrameUrl("");
            }
            if (endImageUrl != null) {
                String[] endSplit = endImageUrl.split("/");
                String endPath = URL_PATH + endSplit[endSplit.length - 1];
                videoClip.setEndFrameUrl(endPath);
            } else {
                videoClip.setEndFrameUrl("");
            }
        }
        return plates;
    }

//    public void launchOCR(TreasureVideoEntity videoEntity) {
//        LM mylm = new LM();
//        List<CompletableFuture<LegaVideoClipEntity>> futures = new ArrayList<>();
//        String videoPath = videoEntity.getFilePath();
//        String frameRate = videoEntity.getFrameRate();
//        String videoId = videoEntity.getId();
//        String caseId = videoEntity.getCaseId();
//        try {
//            // 调用 OCR 接口获取识别结果
//            log.info("开始调用动态链接库:{},{}", videoPath);
//            log.info("开始调用动态链接库:{}", frameRate);
//            StopWatch stopWatch = new StopWatch();
//            stopWatch.start();
//            // 分割识别结果
//            //区分dateLoc和 timeLoc的宽度占比
//            double dateRate = 0.4011, timeRate = 0.3274;
//            //分割获取日期和时间
//            String[] datetimeLoc = videoBoxService.getDataLoc(videoId, "datetime");
//            String[] coordLoc = videoBoxService.getDataLoc(videoId, "location");
//            //修改宽度
//            String[] dateLoc = Arrays.copyOf(datetimeLoc, datetimeLoc.length);
//            dateLoc[2] = "" + Double.parseDouble(datetimeLoc[2]) * dateRate;
//
//            //修改x轴
//            String[] timeLoc = Arrays.copyOf(datetimeLoc, datetimeLoc.length);
//            timeLoc[0] = "" + (Double.parseDouble(datetimeLoc[0]) + Double.parseDouble(datetimeLoc[2]) * (1 - timeRate));
//            timeLoc[2] = "" + Double.parseDouble(datetimeLoc[2]) * timeRate;
//
//            String s = mylm.callOCR(videoPath, frameRate, dateLoc, timeLoc, coordLoc);
//            stopWatch.stop();
//            log.info("接收到返回的字符串：{},耗时：{} s", s, stopWatch.getTotalTimeSeconds());
//            // 分割识别结果
//            String[] plates = s.split(";");
//            log.info("车牌数：{}", plates.length);
//            for (String plate : plates) {
//                CompletableFuture<LegaVideoClipEntity> future = CompletableFuture.supplyAsync(() -> {
//                    try {
//                        return processPlate(plate, videoPath, frameRate, videoId, caseId);
//                    } catch (Exception e) {
//                        log.error("处理车牌 {} 时发生异常", plate, e);
//                        return null;
//                    }
//                });
//                futures.add(future);
//            }
//
//            // 等待所有任务完成并收集结果
//            List<LegaVideoClipEntity> legaVideoClipEntities = futures.stream()
//                    .map(CompletableFuture::join)
//                    .filter(entity -> entity != null) // 过滤掉处理失败的结果
//                    .collect(Collectors.toList());
//
//            // 批量入库
//            if (!legaVideoClipEntities.isEmpty()) {
//                legaVideoClipService.saveBatch(legaVideoClipEntities);
//            }
//            // 将视频状态改为推理完成
//            LambdaUpdateWrapper<TreasureVideoEntity> updateWrapper = new LambdaUpdateWrapper<>();
//            updateWrapper.eq(TreasureVideoEntity::getId, videoId)
//                    .set(TreasureVideoEntity::getStatus, VIDEO_RESULT_SUCCESS.getCode());
//            treasureVideoService.update(updateWrapper);
//            log.info("结束运行！");
//        } catch (Exception e) {
//            log.error("处理过程中出现异常", e);
//            throw e; // 或者根据需要处理异常
//        }
//    }

//    public LegaVideoClipEntity processPlate(String plate, String videoPath, String frameRate, String videoId, String caseId) throws Exception {
//        log.info("处理车牌: {}", plate);
//        String[] info = plate.split(",");
//        if (info.length < 17) {
//            log.warn("车牌信息不完整: {}", plate);
//            return null;
//        }
//
//        // 将开始时间和结束时间 往前移动一秒 使得播放效果更好，如果时间为00:00:00 则不需要
//        if (!"00:00:00".equals(info[0])) {
//            info[0] = DateTimeValidator.StringTimeAdd(info[0], -1);
//        }
//
//        // 创建 LegaVideoClipEntity 对象并设置属性
//        LegaVideoClipEntity videoClip = new LegaVideoClipEntity()
//                .setStartFrame(info[0])
//                .setEndFrame(info[1])
//                .setPlate(info[2])
//                .setLocation(info[3])
//                .setStartTime(info[4])
//                .setEndTime(info[5])
//                .setConfidence(info[6])
//                .setColor(info[7])
//                .setLabel(info[8])
//                .setPoint1_x(info[9])
//                .setPoint1_y(info[10])
//                .setPoint2_x(info[11])
//                .setPoint2_y(info[12])
//                .setPoint3_x(info[13])
//                .setPoint3_y(info[14])
//                .setPoint4_x(info[15])
//                .setPoint4_y(info[16]);
//
//        // 设置未传给动态链接库的字段
//        videoClip.setVideoId(videoId)
//                .setCaseId(caseId);
//
//        // 数据筛选逻辑
//        // 筛选 1.粤Z只能是黑色，不符合的去掉。2.中文开头的话只能是粤开头，中文结束的话只能是港或澳结尾。3.结尾是中文，开头只能是粤 4. 如果位置几乎相同 则取置信度最高的
//        // 1.  videoClip的color属性是黑色 与 plate只能是"粤Z"开头 必须同时满足才能 save
//        if (videoClip.getColor().equals("黑色") || videoClip.getPlate().startsWith("粤Z")) {
//            if (!(videoClip.getColor().equals("黑色") && videoClip.getPlate().startsWith("粤Z") && videoClip.getPlate().length() == 7 && (videoClip.getPlate().endsWith("港") || videoClip.getPlate().endsWith("澳")))) {
//                log.info("问题数据筛选出");
//                log.info(videoClip.toString());
//                return null;
//            }
//        }
//        if (!videoClip.getPlate().startsWith("粤")) {
//            videoClip.setPlateForeign(videoClip.getPlate());
//            videoClip.setPlate("");
//        }
//
//        videoClip.setStartTime(CharUtil.removeChineseCharacters(videoClip.getStartTime()));
//        videoClip.setEndTime(CharUtil.removeChineseCharacters(videoClip.getEndTime()));
//
//        // 缓存开始时间和结束时间两帧图片的路径
//        String startImageUrl = "/mydir/tduckUpload/images" + CommonConstants.URL_SEPARATOR + IdUtil.simpleUUID() + cn.hutool.core.util.CharUtil.DOT + "jpg";
//        String endImageUrl = "/mydir/tduckUpload/images" + CommonConstants.URL_SEPARATOR + IdUtil.simpleUUID() + cn.hutool.core.util.CharUtil.DOT + "jpg";
//
//        // 确保目录存在并且可写
////        File dir = new File("/mydir/tduckUpload/images");
////        if (!dir.exists()) {
////            if (!dir.mkdirs()) {
////                log.error("无法创建目录: {}", dir.getAbsolutePath());
////                return null;
////            }
////        }
////        if (!dir.canWrite()) {
////            log.error("无权写入目录: {}", dir.getAbsolutePath());
////            return null;
////        }
//
//        // 将秒数转换为帧数
//        int startFrameNum = DateTimeValidator.convertToSeconds(videoClip.getStartFrame()) * (int) Double.parseDouble(frameRate);
//        int endFrameNum = DateTimeValidator.convertToSeconds(videoClip.getEndFrame()) * (int) Double.parseDouble(frameRate);
//
//        // 获取视频当前时间图像
//        VideoUtils.fetchFrameByNumber(videoPath, startImageUrl, startFrameNum);
//        VideoUtils.fetchFrameByNumber(videoPath, endImageUrl, endFrameNum);
//
//        // 构造文件访问路径
//        String[] startSplit = startImageUrl.split("/");
//        String[] endSplit = endImageUrl.split("/");
//        String startPath = "http://127.0.0.1:9091/download/images/" + startSplit[startSplit.length - 1];
//        String endPath = "http://127.0.0.1:9091/download/images/" + endSplit[endSplit.length - 1];
//
//        videoClip.setStartFrameUrl(startPath);
//        videoClip.setEndFrameUrl(endPath);
//
//        return videoClip;
//    }


//    /**
//     * @param videoPath
//     * @param frameRate
//     * @param videoId
//     * @param caseId
//     * @param videoTime
//     */
//    @Override
//    public void analysisVideo(String videoPath, String frameRate, String videoId, String caseId, String videoTime) {
//        List<CompletableFuture<LegaVideoClipEntity>> futures = new ArrayList<>();
//        try {
//            // 调用 OCR 接口获取识别结果
//            log.info("开始调用获取视频片段信息链接库:{},{}", videoPath, frameRate);
//            //获取车牌框位置信息
//            String[] datetimeLoc = videoBoxService.getDataLoc(videoId, "datetime");
//            String[] coordLoc = videoBoxService.getDataLoc(videoId, "location");
//            if (datetimeLoc == null || datetimeLoc.length < 4 || coordLoc == null || coordLoc.length < 4) {
//                log.warn("视频未解析相关坐标信息: {}", videoId);
//                return;
//            }
//
//            // 分割识别结果
//            //区分dateLoc和 timeLoc的宽度占比
//            double dateRate = 0.4011, timeRate = 0.3274;
//            //分割获取日期和时间
//            //修改宽度
//            String[] dateLoc = Arrays.copyOf(datetimeLoc, datetimeLoc.length);
//            dateLoc[2] = "" + Double.parseDouble(datetimeLoc[2]) * dateRate;
//
//            //修改x轴
//            String[] timeLoc = Arrays.copyOf(datetimeLoc, datetimeLoc.length);
//            timeLoc[0] = "" + (Double.parseDouble(datetimeLoc[0]) + Double.parseDouble(datetimeLoc[2]) * (1 - timeRate));
//            timeLoc[2] = "" + Double.parseDouble(datetimeLoc[2]) * timeRate;
//
//            dateLoc = new String[]{"0.02","0","0.13","0.1"};
//            timeLoc = new String[]{"0.29","0","0.11","0.1"};
//            coordLoc = new String[]{"0","0.9","0.51","0.10"};
//            //获取车牌
//            log.info("dateLoc:{},timeLoc:{},coordLoc:{}", dateLoc, timeLoc,coordLoc);
//            // 删除结束
//            List<LegaVideoClipEntity> plates = getVideoClips(videoPath, frameRate, videoTime, dateLoc, timeLoc, coordLoc);
//
//            log.info("车牌数：{}", plates.size());
//            for (LegaVideoClipEntity plate : plates) {
//                CompletableFuture<LegaVideoClipEntity> future = CompletableFuture.supplyAsync(() -> {
//                    try {
//                        return processPlate2(plate, videoPath, frameRate, videoId, caseId);
//                    } catch (Exception e) {
//                        log.error("处理车牌 {} 时发生异常", plate, e);
//                        return null;
//                    }
//                });
//                futures.add(future);
//            }
//
//            // 等待所有任务完成并收集结果
//            List<LegaVideoClipEntity> legaVideoClipEntities = futures.stream()
//                    .map(CompletableFuture::join)
//                    .filter(entity -> entity != null) // 过滤掉处理失败的结果
//                    .collect(Collectors.toList());
//
//            // 批量入库
//            if (!legaVideoClipEntities.isEmpty()) {
//                legaVideoClipService.saveBatch(legaVideoClipEntities);
//            }
//            // 将视频状态改为推理完成
//            LambdaUpdateWrapper<TreasureVideoEntity> updateWrapper = new LambdaUpdateWrapper<>();
//            updateWrapper.eq(TreasureVideoEntity::getId, videoId)
//                    .set(TreasureVideoEntity::getStatus, VIDEO_RESULT_SUCCESS.getCode());
//            treasureVideoService.update(updateWrapper);
//            log.info("结束运行！");
//        } catch (Exception e) {
//            log.error("处理过程中出现异常", e);
//            throw e; // 或者根据需要处理异常
//        }
//    }


//    /**
//     *  需要整理 一下
//     * 推理视频返回 视频切片entity
//     * @param videoPath 视频路径
//     * @param frameRate 视频帧率
//     * @param videoTime 视频时长
//     * @param dateLoc 时间识别位置
//     * @param timeLoc
//     * @param coordLoc 地点识别位置
//     * @return
//     */
//    public List<LegaVideoClipEntity> getVideoClips(String videoPath, String frameRate, String videoTime, String[] dateLoc, String[] timeLoc, String[] coordLoc) {
//        System.out.println("==================分析===========================");
//        log.info("videoPath:{},frameRate:{},videoTime:{}", videoPath, frameRate, videoTime);
//
//        // 将00:01:11 转成秒
//        // 总的时间
//        int videSeconds = DateTimeValidator.convertToSeconds(videoTime);
//
//        // 帧率
//        double vFrameRate = Double.parseDouble(frameRate);
//
//        // 总的帧数
//        int totalFrame = (int) (videSeconds * vFrameRate);
//
//        List<LegaVideoClipEntity> cliplist = new ArrayList<>();
//        //初始化模型
//        LM mylm = new LM();
//        //当前的时间
//        String currentDate = "";
//        String currentTime = "";
//        //正确的日期、时间、帧
//        String correctDate = "";
//        String correctTime = "";
//        int correctFrame = 0;
//        //视频是否有时间校验成功的
//        boolean valid_time = false;
//
//        //映射
//        Map<String, Integer> plateToIndexMap = new HashMap<>();
//
//        for (int f = 0; f < totalFrame; f++) {
//            String frameStr = String.valueOf(f);
//            log.info("frameStr:{}", frameStr);
//            //抽帧
//            if (f % DETECT_PLATE_SKIP == 0) {
//                log.info("===============车牌识别=================");
//                //解析每帧的时间
//                String date = mylm.analysisText(videoPath, frameStr, dateLoc);
//                String time = mylm.analysisText(videoPath, frameStr, timeLoc);
//                String coord = mylm.analysisText(videoPath, frameStr, coordLoc);
//                log.info("date:{},time:{},coord:{}", date, time, coord);
//                //当未识别到正确时间时记录当前日期和时间
//                if (!valid_time) {
//                    currentDate = date;
//                    currentTime = time;
//                }
//                String plateResult = mylm.analysisPlate(videoPath, frameStr);
//                //获取车牌相关信息
//                LegaVideoClipEntity clipEntity = getFromORCCall(plateResult);
//                log.info("plateResult:{}", clipEntity);
//                if (clipEntity == null || clipEntity.getPlate() == null || clipEntity.getPlate().isEmpty()) {
//                    continue;
//                }
//                //判断是否已经存在该车牌信息
//                if (plateToIndexMap.containsKey(clipEntity.getPlate())) {
//                    int index = plateToIndexMap.get(clipEntity.getPlate());
//                    LegaVideoClipEntity find = cliplist.get(index);
//                    find.setEndTime(date + " " + time);
//                    find.setEndFrame(frameStr);
//                    //更新置信度
//                    if (Double.parseDouble(clipEntity.getConfidence()) > Double.parseDouble(find.getConfidence())) {
//                        find.setConfidence(clipEntity.getConfidence());
//                    }
//                } else {
//                    clipEntity.setStartFrame(frameStr);
//                    clipEntity.setEndFrame(frameStr);
//                    clipEntity.setLocation(coord);
//                    clipEntity.setStartTime(date + " " + time);
//                    clipEntity.setEndTime(date + " " + time);
//                    plateToIndexMap.put(clipEntity.getPlate(), cliplist.size());
//                    cliplist.add(clipEntity);
//                }
//
//            }
//            //抽取每一帧的时间
//            else if (f < DETECT_TIME_THRESH) {
//                log.info("==============时间识别阈值处理================");
//                //解析每帧的时间
//                currentDate = mylm.analysisText(videoPath, frameStr, dateLoc);
//                currentTime = mylm.analysisText(videoPath, frameStr, timeLoc);
//                log.info("date:{},time:{}", currentDate, currentTime);
//            }
//
//            //判断是否发现正确的时间
//            if (!valid_time && f % vFrameRate == 0) {
//                if (DateTimeValidator.isValidDate(currentDate) && DateTimeValidator.isValidTime(currentTime)) {
//                    correctDate = currentDate;
//                    correctTime = currentTime;
//                    correctFrame = f;
//                    valid_time = true;
//                }
//            }
//        }
//
//
//
//
//
//
//
//
//
//        System.out.println("valid_time:" + valid_time);
//        log.info("打印校验前的数据");
//        cliplist.forEach(clipEntity ->log.info("{}", clipEntity));
//        //未发现正确的时间，设置默认值
//        if(!valid_time){
//            //默认第一帧时间为当前时间
//            LocalDateTime defaultDate=LocalDateTime.now();
//            for(int i=0; i<cliplist.size(); i++){
//                LegaVideoClipEntity clip=cliplist.get(i);
//                clip.setStartTime(defaultDate.plusSeconds((long) (Integer.parseInt(clip.getStartTime())/vFrameRate)).format(formatter));
//                clip.setEndTime(defaultDate.plusSeconds((long)( Integer.parseInt(clip.getEndFrame())/vFrameRate)).format(formatter));
//            }
//        }else{
//            LocalDateTime correctDateTime = LocalDateTime.parse(correctDate + " " + correctTime,formatter);
//            for(int i = 0;i < cliplist.size(); i++){
//                LegaVideoClipEntity clip = cliplist.get(i);
//
//                if(DateTimeValidator.isValidDateTime(clip.getStartTime())){
//                    clip.setStartTime(correctDateTime.plusSeconds((long)((Integer.parseInt(clip.getStartFrame())- correctFrame)/vFrameRate)).format(formatter));
//                }
//                if(DateTimeValidator.isValidDateTime(clip.getEndTime())){
//                    clip.setEndTime(correctDateTime.plusSeconds((long)((Integer.parseInt(clip.getEndFrame())- correctFrame)/vFrameRate)).format(formatter));
//                }
//            }
//        }
//        log.info("打印校验后的数据");
//        cliplist.forEach(clipEntity ->log.info("{}", clipEntity));
//        //过滤掉置信度低的和出现时间少的车牌信息
//        log.info("输出最终结果");
//        return cliplist.stream().filter(
//                clip -> {
//                    if(Double.parseDouble(clip.getConfidence())<CONFIDENCE_THRESH){
//                        return false;
//                    }
//                    if(Integer.parseInt(clip.getEndFrame())-Integer.parseInt(clip.getStartFrame())<FRAME_THRESH){
//                        return false;
//                    }
//                    return true;
//                }
//        ).peek(clip->{
//            log.info("{}", clip);
//        }).collect(Collectors.toList());
//    }


}
