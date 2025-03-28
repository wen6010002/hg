package cn.szhg.videoanalysisweb.service.impl;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.videoanalysisweb.utils.video.VideoUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.szhg.videoanalysisweb.dto.IntervalDto;
import cn.szhg.videoanalysisweb.dto.PlaceMapDto;
import cn.szhg.videoanalysisweb.dto.PlaceTrajectoryDto;
import cn.szhg.videoanalysisweb.entity.LegaVideoClipEntity;
import cn.szhg.videoanalysisweb.entity.TreasureVideoEntity;
import cn.szhg.videoanalysisweb.infrastructure.mysql.mapper.LegaVideoClipMapper;
import cn.szhg.videoanalysisweb.result.Result;
import cn.szhg.videoanalysisweb.service.LegaVideoClipService;
import cn.szhg.videoanalysisweb.utils.DateTimeValidator;
import cn.szhg.videoanalysisweb.vo.PlaceMapVo;
import cn.szhg.videoanalysisweb.vo.VideoChangeVo;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.aop.framework.AopContext;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;


import java.io.File;
import java.io.FileInputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import static cn.szhg.videoanalysisweb.constant.VideoPathOrDirConstants.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class LegaVideoClipServiceImpl extends ServiceImpl<LegaVideoClipMapper, LegaVideoClipEntity> implements LegaVideoClipService {

    private final TransactionTemplate transactionTemplate;
    private final TreasureVideoServiceImpl treasureVideoServiceImpl;


    @Override
    public Boolean mergeIds(LegaVideoClipEntity legaVideoClip) {
        log.info("merge ids: {}", legaVideoClip.getIds());
        List<String> ids = Arrays.asList(legaVideoClip.getIds().split(","));
        LegaVideoClipService treasureSliceSummaryService = (LegaVideoClipService) AopContext.currentProxy();

        //合并这些ids中包含的数据

        transactionTemplate.execute(status -> {
            try {
                //1.删除老的记录
                treasureSliceSummaryService.removeByIds(ids);
                //2.生成新的一条记录
                treasureSliceSummaryService.save(legaVideoClip);
                return true;
            } catch (Exception e) {
                return false;
            }
        });
        return null;
    }

    @Override
    public PlaceMapVo getPlaceMap(String place, String caseId) {
        PlaceMapVo placeMapVo = new PlaceMapVo();
        // 查詢车牌相关數據
        LambdaQueryWrapper<LegaVideoClipEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(LegaVideoClipEntity::getCaseId, caseId);
        if (StrUtil.isNotBlank(place)) {
            queryWrapper.and(
                    w -> w.eq(LegaVideoClipEntity::getPlate, place).or().eq(LegaVideoClipEntity::getPlateForeign, place)
            );
        }
        List<LegaVideoClipEntity> list = this.list(queryWrapper);
        // 获取list中LegaVideoClipEntity的start_time最大时间和最小时间 注入到placeMapVo的allEndTime 和allStartTime中

        // 获取list中LegaVideoClipEntity的start_time最大时间 返回 String
        String allStartTime = list.stream().map(LegaVideoClipEntity::getStartTime).min(Comparator.naturalOrder()).get();
        placeMapVo.setAllStartTime(allStartTime);
        String allEndTime = list.stream().map(LegaVideoClipEntity::getEndTime).max(Comparator.naturalOrder()).get();
        placeMapVo.setAllEndTime(allEndTime);
        // 按照 LegaVideoClipEntity的location进行分组 得到每个地点分组中 最小的startTime 和 最大的endTime
        Map<String, List<LegaVideoClipEntity>> groupByLocation = list.stream().collect(Collectors.groupingBy(LegaVideoClipEntity::getLocation));
        List<IntervalDto> interval = groupByLocation.entrySet().stream().map(entry -> {
            String location = entry.getKey();
            List<LegaVideoClipEntity> legaVideoClipEntities = entry.getValue();
            String startTime = legaVideoClipEntities.stream().map(LegaVideoClipEntity::getStartTime).min(Comparator.naturalOrder()).get();
            String endTime = legaVideoClipEntities.stream().map(LegaVideoClipEntity::getEndTime).max(Comparator.naturalOrder()).get();
            return new IntervalDto(startTime, endTime, location);
        }).collect(Collectors.toList());
        placeMapVo.setInterval(interval);
        return placeMapVo;
    }

    @Override
    public Result<List<LegaVideoClipEntity>> listLegaVideoClip(LegaVideoClipEntity videoClip) {
        List<LegaVideoClipEntity> list = baseMapper.getVideoClipList(videoClip);
        // 处理路径filePath，将/mydir/tduckUpload/18a642a6c5174665bf75900f1b7d20a2.mp4 转化为 /download/18a642a6c5174665bf75900f1b7d20a2.mp4
        for (LegaVideoClipEntity legaVideoClipEntity : list) {
            String filePath = legaVideoClipEntity.getFilePath();
            if (filePath != null && filePath.startsWith("/mydir/tduckUpload/")) {
                String newFilePath = "/download/" + filePath.substring(filePath.lastIndexOf("/") + 1);
                legaVideoClipEntity.setFilePath(newFilePath);
            }
        }
        // 定义时间格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        // 对列表进行排序
        list.sort((dto1, dto2) -> {
            LocalDateTime time1 = null;
            LocalDateTime time2 = null;
            try {
                time1 = LocalDateTime.parse(dto1.getStartTime(), formatter);
            } catch (DateTimeParseException e) {
                return 0; // 如果时间无法解析，返回 0 表示相等
            }
            try {
                time2 = LocalDateTime.parse(dto2.getStartTime(), formatter);
            } catch (DateTimeParseException e) {
                return 0; // 如果时间无法解析，返回 0 表示相等
            }
            return time1.compareTo(time2);
        });
        Result<List<LegaVideoClipEntity>> result = Result.success(list);
        // 查询是否有视频的时间有问题
        StringBuilder videoIds = new StringBuilder();
        // 1.将list中LegaVideoClipEntity按照video_id 进行分组，分组后获取每一组的start_time
        Map<String, List<LegaVideoClipEntity>> groupByVideoId = list.stream().collect(Collectors.groupingBy(LegaVideoClipEntity::getVideoId));
        groupByVideoId.forEach((videoId, legaVideoClipEntities) -> {
            if (legaVideoClipEntities.size() > 1) {
                // 判断legaVideoClipEntities中的所有start_time时间是否都符合格式要求 YY-MM-DD HH:mm:ss 返回 true or false
                boolean isValidDateTime = legaVideoClipEntities.stream().allMatch(legaVideoClipEntity -> DateTimeValidator.isValidDateTime(legaVideoClipEntity.getStartTime()));
                if (!isValidDateTime) {
                    videoIds.append(",");
                    videoIds.append(videoId);
                }
            }
        });
        result.setMsg(videoIds.toString());
        return result;
    }

    @Override
    public List<VideoChangeVo> getVideoTimeIsBadInfo(List<String> videoIds) {
        log.info("通过videoids 查询出所有的视频片段: {}", videoIds);
        List<VideoChangeVo> videoChangeVos = new ArrayList<>();
        // 通过videoids 查询出所有的视频片段
        LambdaQueryWrapper<LegaVideoClipEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(!videoIds.isEmpty(), LegaVideoClipEntity::getVideoId, videoIds);
        List<LegaVideoClipEntity> list = this.list(queryWrapper);

        log.info("通过videoids 查询出所有的视频片段: {}", list);
        // 对list按video_id 分组
        Map<String, List<LegaVideoClipEntity>> groupByVideoId = list.stream()
                .collect(Collectors.groupingBy(LegaVideoClipEntity::getVideoId));
        log.info("===通过videoids 查询出所有的视频片段: {}", groupByVideoId);
        if (groupByVideoId == null) {
            return videoChangeVos;
        }
        groupByVideoId.forEach((videoId, legaVideoClipEntities) -> {
            if (legaVideoClipEntities != null && legaVideoClipEntities.size() > 0) {

                // 通过video_id查询filePath
                // 获取视频的第一帧路径legaVideoClipEntities.get(0).getVideoPath() 的后缀为.mp4 换位 .jpg todo 换成 video表
                // 通过 video_id 查询视频的第一帧路径
//                legaVideoClipEntities.get(0).getVideoId();
//                LambdaQueryWrapper<TreasureVideoEntity> queryWrapper1 = new LambdaQueryWrapper<>();
//                queryWrapper1.eq(TreasureVideoEntity::getId, videoId);
//                queryWrapper1.select(TreasureVideoEntity::getFilePath);
//
//                TreasureVideoEntity one = treasureVideoServiceImpl.getOne(queryWrapper1);
//                String image = one.getFilePath().replace(".mp4", ".jpg");
//                if (legaVideoClipEntities.get(0).getFilePath() != null) {
//                    image = one.getFilePath().replace(".mp4", ".jpg");
//                }
//                String location = legaVideoClipEntities.get(0).getLocation();
//                VideoChangeVo videoChangeVo = new VideoChangeVo(videoId, location, "", image);
//                videoChangeVos.add(videoChangeVo);

                // 通过video_id查询filePath
                // 获取视频的第一帧路径legaVideoClipEntities.get(0).getVideoPath() 的后缀为.mp4 换位 .jpg todo 换成 video表
                // 通过 video_id 查询视频的第一帧路径
                LambdaQueryWrapper<TreasureVideoEntity> queryWrapper1 = new LambdaQueryWrapper<>();
                queryWrapper1.eq(TreasureVideoEntity::getId, videoId);
                queryWrapper1.select(TreasureVideoEntity::getFilePath);
                log.info("0000000000000000000000000000000000000");
                List<TreasureVideoEntity> list1 = treasureVideoServiceImpl.list(queryWrapper1);
                log.info("1111111111111111111111111111111111111");
                String filePath = list1.get(0).getFilePath();
                String image = "";
                if (filePath != null) {
                    image = filePath.replace(".mp4", ".jpg")
                            .replace("/mydir/tduckUpload/", "http://127.0.0.1:9091/download/");
                }
                String location = "";
                if (legaVideoClipEntities.get(0) != null) {
                    location = legaVideoClipEntities.get(0).getLocation();
                }
                VideoChangeVo videoChangeVo = new VideoChangeVo(videoId, location, "", image);
                videoChangeVos.add(videoChangeVo);
            }
        });
        // 將 videoChangeVos 按照  time 進行排序 time 為字符串類型

        return videoChangeVos;
    }

    @Override
    public Boolean updateVidelTimeAndLocation(List<VideoChangeVo> videoChangeVos) {
        // 获取当前对象的代理对象
        LegaVideoClipServiceImpl proxy = (LegaVideoClipServiceImpl) AopContext.currentProxy();
        // 加上事务
        transactionTemplate.execute(status -> {
            try {
                // 根据videoChangeVo中的id 作为 video_id 去LegaVideoClipEntity中查询对应的数据
                for (VideoChangeVo videoChangeVo : videoChangeVos) {
                    // 对videoChangeVo 中的时间进行非空判断
                    if (StrUtil.isBlank(videoChangeVo.getTime())) {
                        continue;
                    }

                    //第一次出现的正确的地点
                    LambdaQueryWrapper<LegaVideoClipEntity> queryWrapper = new LambdaQueryWrapper<>();
                    queryWrapper.eq(LegaVideoClipEntity::getVideoId, videoChangeVo.getId());
                    List<LegaVideoClipEntity> list = this.list(queryWrapper);
                    // 得到所有的视频切片数据
                    for (LegaVideoClipEntity legaVideoClipEntity : list) {
                        // 将开始时间和结束时间进行更新，start_time = videoChangeVo.getTime() + start_frame  end_time = videoChangeVo.getTime() + end_frame
                        if (legaVideoClipEntity.getStartFrame() == null) {
                            continue;
                        }
                        legaVideoClipEntity.setStartTime(DateTimeValidator.StringDateAdd(videoChangeVo.getTime(), legaVideoClipEntity.getStartFrame()));
                        legaVideoClipEntity.setEndTime(DateTimeValidator.StringDateAdd(videoChangeVo.getTime(), legaVideoClipEntity.getEndFrame()));
                        legaVideoClipEntity.setLocation(videoChangeVo.getPlace());
                        proxy.saveOrUpdate(legaVideoClipEntity);

                    }


                }
                return true;
            } catch (Exception e) {
                return false;
            }
        });
        return Boolean.TRUE;
    }

    @Override
    public List<PlaceMapDto> placeFrameImg(String caseId, String plate) throws Exception {
        log.info("通过caseId和车牌信息查出所有视频切片记录: {}", caseId);
        log.info("通过caseId和车牌信息查出所有视频切片记录: {}", plate);
        List<PlaceMapDto> placeMapDtos = new ArrayList<>();
        // 通过caseId和车牌信息查出所有视频切片记录
        LambdaQueryWrapper<LegaVideoClipEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(LegaVideoClipEntity::getCaseId, caseId);
        queryWrapper.and(
                w -> w.eq(LegaVideoClipEntity::getPlate, plate).or().eq(LegaVideoClipEntity::getPlateForeign, plate)
        );
        List<LegaVideoClipEntity> list = this.list(queryWrapper);


        for (LegaVideoClipEntity legaVideoClipEntity : list) {
            try {
                // 获取视频的时间和位置
                String time = legaVideoClipEntity.getStartTime();
                String endTime = legaVideoClipEntity.getEndTime();
                String location = legaVideoClipEntity.getLocation();
                String startFrameUrl = legaVideoClipEntity.getStartFrameUrl();
                String endFrameUrl = legaVideoClipEntity.getEndFrameUrl();
                // 创建PlaceMapDto对象并添加到列表中
                PlaceMapDto placeMapDto = new PlaceMapDto(startFrameUrl, time, location + "-进入");
                PlaceMapDto placeMapDto2 = new PlaceMapDto(endFrameUrl, endTime, location + "-离开");
                placeMapDtos.add(placeMapDto);
                placeMapDtos.add(placeMapDto2);
                log.info("成功处理视频: ");
            } catch (Exception e) {
                log.error("处理视频时发生错误: " + e.getMessage());
                throw new Exception("处理视频时发生错误: " + e.getMessage(), e);
            }
        }
        // 将 placeMapDtos 按照time属性 进行时间排序需要先将时间转化年月日时分秒再排序
        // 输出排序后的结果
        // 定义时间格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        // 对列表进行排序
        placeMapDtos.sort((dto1, dto2) -> {
            LocalDateTime time1 = null;
            LocalDateTime time2 = null;
            try {
                time1 = LocalDateTime.parse(dto1.getTime(), formatter);
            } catch (DateTimeParseException e) {
                log.info("无法解析时间字符串: " + dto1.getTime() + " - " + e.getMessage());
                return 0; // 如果时间无法解析，返回 0 表示相等
            }
            try {
                time2 = LocalDateTime.parse(dto2.getTime(), formatter);
            } catch (DateTimeParseException e) {
                log.info("无法解析时间字符串: " + dto2.getTime() + " - " + e.getMessage());
                return 0; // 如果时间无法解析，返回 0 表示相等
            }
            int result = time2.compareTo(time1);
            return result;
        });
        // 將placeMapDtos倒過來
        Collections.reverse(placeMapDtos);
        return placeMapDtos;
    }

    private String getVideoMergeFilePath(String caseId, String plate) {
        //判断合并文件目录夹是否存在
        File caseDir = new File(VIDEO_MERGE_DIR + File.separator + caseId);
        if (!caseDir.exists()) {
            caseDir.mkdirs();
        }
        String filename = plate + ".mp4";
        return VIDEO_MERGE_DIR + File.separator + caseId + File.separator + filename;
    }

    @Override
    public ResponseEntity<Resource> placeFrameVideoExport(String caseId, String plate) throws Exception {
        log.info("通过caseId和车牌信息查出所有视频切片记录: {}", caseId);
        log.info("通过caseId和车牌信息查出所有视频切片记录: {}", plate);


        if (StringUtils.isBlank(caseId) || StringUtils.isBlank(plate)) {
            throw new RuntimeException("caseId和车牌信息不能为空");
        }
        String filePath = getVideoMergeFilePath(caseId, plate);
        // 判断文件是否存在
        File file = new File(filePath);
        String filename = file.getName();
        if (file.exists()) {
            log.info("文件存在，直接返回文件");
            InputStreamResource resource;

            resource = new InputStreamResource(new FileInputStream(file));
            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + URLEncoder.encode(filename, StandardCharsets.UTF_8) + "\"");
            headers.add("Cache-Control", "no-cache, no-store, must-revalidate");
            headers.add("Pragma", "no-cache");
            headers.add("Expires", "0");
            headers.add("content-type", "application/octet-stream");
            return ResponseEntity.ok()
                    .headers(headers)
                    .contentLength(file.length())
                    .contentType((MediaType.parseMediaType("application/octet-stream")))
                    .body(resource);
        } else {
            // 文件不存在通过线程执行合并视频
            new Thread(() -> {
                log.info("开始合并视频");
                saveMergeVideoByCaseIdAndPlate(caseId, plate);
                log.info("合并视频完成");
            }).start();

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + URLEncoder.encode(filename, StandardCharsets.UTF_8) + "\"")
                    .contentLength(0)
                    .contentType((MediaType.parseMediaType("application/octet-stream")))
                    .body(null);
        }
    }

    /**
     * 合并视频
     *
     * @param outFilePath 文件输出路径
     * @param videoPath   视频路径
     * @param list        切片
     */
    private void saveMergeVideoWithClips(String outFilePath, String videoPath, List<LegaVideoClipEntity> list) {

        List<CompletableFuture<String>> clipVideoTasks = new ArrayList<>();
        File dir = new File(VIDEO_TEMP_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        for (LegaVideoClipEntity legaVideoClipEntity : list) {
            //加线程池
            CompletableFuture<String> task = CompletableFuture.supplyAsync(() -> {
                try {
                    // 获取视频的时间和位置
                    int startSecond = DateTimeValidator.convertToSeconds(legaVideoClipEntity.getStartFrame());
                    int endSecond = DateTimeValidator.convertToSeconds(legaVideoClipEntity.getEndFrame());

                    log.info("开始处理：开始时间: {},结束时间:{}", startSecond, endSecond);
                    String tempFilePath = VIDEO_TEMP_DIR + File.separator + IdUtil.simpleUUID() + cn.hutool.core.util.CharUtil.DOT + "mp4";
                    VideoUtils.clipVideo(videoPath, tempFilePath, startSecond, endSecond - startSecond + 1);
                    log.info("开始时间: {},结束时间:{},地址:{}", startSecond, endSecond, tempFilePath);
                    return tempFilePath;
                } catch (Exception e) {
                    log.error("处理视频时发生错误: " + e.getMessage());
                    return "";
                }
            });
            clipVideoTasks.add(task);
        }
        // 等待所有任务完成
        CompletableFuture.allOf(clipVideoTasks.toArray(new CompletableFuture[0])).join();

        List<String> clipVideoPaths = clipVideoTasks.stream()
                .map(CompletableFuture::join)
                .filter(StringUtils::isNotBlank)
                .toList();
        VideoUtils.mergeVideos(clipVideoPaths.toArray(new String[0]), outFilePath);
        log.info("合并后的视频地址: " + outFilePath);

        //删除临时文件
        for (String clipVideoPath : clipVideoPaths) {
            Thread.ofVirtual().start(() -> {
                File file = new File(clipVideoPath);
                if (file.exists()) {
                    file.delete();
                    log.info("删除临时文件成功: " + clipVideoPath);
                }
            });
        }
    }

    /**
     * 根据caseId和车牌信息合并车牌视频
     *
     * @param caseId caseId
     * @param plate  车牌
     */
    @Override
    public void saveMergeVideoByCaseIdAndPlate(String caseId, String plate) {

        // 通过caseId和车牌信息查出所有视频切片记录
        LambdaQueryWrapper<LegaVideoClipEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(LegaVideoClipEntity::getCaseId, caseId);
        queryWrapper.and(
                w -> w.eq(LegaVideoClipEntity::getPlate, plate).or().eq(LegaVideoClipEntity::getPlateForeign, plate)
        );
        //按开始帧升序
        queryWrapper.orderByAsc(LegaVideoClipEntity::getStartFrame);
        List<LegaVideoClipEntity> list = this.list(queryWrapper);
        if (list.isEmpty()) {
            // 查无地址
            return;
        }
        TreasureVideoEntity video = treasureVideoServiceImpl.lambdaQuery().eq(TreasureVideoEntity::getId, list.get(0).getVideoId()).one();
        String videoPath = video.getFilePath();
        String outFilePath = getVideoMergeFilePath(caseId, plate);
        saveMergeVideoWithClips(outFilePath, videoPath, list);
    }

    @Override
    public void saveMergeVideoByVideoId(String videoId) {
        TreasureVideoEntity video = treasureVideoServiceImpl.lambdaQuery().eq(TreasureVideoEntity::getId, videoId).one();
        if (video == null) {
            return;
        }
        LambdaQueryWrapper<LegaVideoClipEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(LegaVideoClipEntity::getCaseId, video.getCaseId());
        queryWrapper.eq(LegaVideoClipEntity::getVideoId, videoId);
        //按开始帧升序
        queryWrapper.orderByAsc(LegaVideoClipEntity::getStartFrame);
        List<LegaVideoClipEntity> list = this.list(queryWrapper);
        if (list.isEmpty()) {
            // 查无地址
            return;
        }

        //车牌->视频切片
        Map<String, List<LegaVideoClipEntity>> plateToVideoClipMap = new HashMap<>();
        for (int i = 0; i < list.size(); i++) {
            LegaVideoClipEntity legaVideoClipEntity = list.get(i);
            String plate = legaVideoClipEntity.getPlate();
            String foreignPlate = legaVideoClipEntity.getPlateForeign();
            // 车牌
            if (StringUtils.isNotBlank(plate)) {
                if (plateToVideoClipMap.containsKey(plate)) {
                    plateToVideoClipMap.get(plate).add(legaVideoClipEntity);
                } else {
                    plateToVideoClipMap.put(plate, new ArrayList<>());
                    plateToVideoClipMap.get(plate).add(legaVideoClipEntity);
                }
            }
            // 不相等的时候 港牌
            if (!StringUtils.equals(plate, foreignPlate) && StringUtils.isNotBlank(foreignPlate)) {
                if (plateToVideoClipMap.containsKey(foreignPlate)) {
                    plateToVideoClipMap.get(plate).add(legaVideoClipEntity);
                } else {
                    plateToVideoClipMap.put(foreignPlate, new ArrayList<>());
                    plateToVideoClipMap.get(foreignPlate).add(legaVideoClipEntity);
                }
            }
        }
        String videoPath = video.getFilePath();
        String caseId = video.getCaseId();
        log.info("saveClip:{}", plateToVideoClipMap);
        for (Map.Entry<String, List<LegaVideoClipEntity>> entry : plateToVideoClipMap.entrySet()) {
            String plate = entry.getKey();
            List<LegaVideoClipEntity> videoClipList = entry.getValue();
            String outFilePath = getVideoMergeFilePath(caseId, plate);
            saveMergeVideoWithClips(outFilePath, videoPath, videoClipList);
        }

    }

    @Override
    public void deleteMergeVideoByCaseIdAndPlate(String caseId, String plate) {
        String filePath = getVideoMergeFilePath(caseId, plate);
        File file = new File(filePath);
        if (file.exists()) {
            boolean t = file.delete();
            if (t) {
                log.info("删除合并视频成功: " + filePath);
            } else {
                log.info("删除合并视频失败: " + filePath);
            }
        }
    }

    @Override
    public void deleteMergerVideoByVideoId(String videoId) {
        TreasureVideoEntity video = treasureVideoServiceImpl.lambdaQuery().eq(TreasureVideoEntity::getId, videoId).one();
        if (video == null) {
            return;
        }
        LambdaQueryWrapper<LegaVideoClipEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(LegaVideoClipEntity::getCaseId, video.getCaseId());
        queryWrapper.eq(LegaVideoClipEntity::getVideoId, videoId);
        //按开始帧升序
        queryWrapper.orderByAsc(LegaVideoClipEntity::getStartFrame);
        List<LegaVideoClipEntity> list = this.list(queryWrapper);
        if (list.isEmpty()) {
            // 查无地址
            return;
        }
        List<String> plateList = list.stream().map(plate -> {
                    List<String> plates = new ArrayList<>();
                    if(StringUtils.isNotBlank(plate.getPlate())){
                        plates.add(plate.getPlate());
                    }
                    if(StringUtils.isNotBlank(plate.getPlateForeign())){
                        plates.add(plate.getPlateForeign());
                    }
                    return plates;
                })
                .flatMap(List::stream)
                .distinct()
                .toList();
        String caseId = video.getCaseId();
        for (String plate : plateList) {
            Thread.ofVirtual().start(() -> {
                deleteMergeVideoByCaseIdAndPlate(caseId, plate);
            });
        }
    }

    @Override
    public void deleteMergeVideoByCaseId(String caseId) {
        LambdaQueryWrapper<LegaVideoClipEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(LegaVideoClipEntity::getCaseId, caseId);
        //按开始帧升序
        queryWrapper.orderByAsc(LegaVideoClipEntity::getStartFrame);
        List<LegaVideoClipEntity> list = this.list(queryWrapper);
        if (list.isEmpty()) {
            // 查无地址
            return;
        }
        List<String> plateList = list.stream().map(plate -> {
                    List<String> plates = new ArrayList<>();
                    if(StringUtils.isNotBlank(plate.getPlate())){
                        plates.add(plate.getPlate());
                    }
                    if(StringUtils.isNotBlank(plate.getPlateForeign())){
                        plates.add(plate.getPlateForeign());
                    }
                    return plates;
                })
                .flatMap(List::stream)
                .distinct()
                .toList();
        for (String plate : plateList) {
            Thread.ofVirtual().start(() -> {
                deleteMergeVideoByCaseIdAndPlate(caseId, plate);
            });
        }
    }

    @Override
    public void deleteFrameImageFileByCaseId(String caseId) {
        LambdaQueryWrapper<LegaVideoClipEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(LegaVideoClipEntity::getCaseId, caseId);
        //按开始帧升序
        queryWrapper.orderByAsc(LegaVideoClipEntity::getStartFrame);
        List<LegaVideoClipEntity> list = this.list(queryWrapper);
        if (list.isEmpty()) {
            // 查无地址
            return;
        }
        List<String> frameNames = list.stream().map(plate ->
                        List.of(plate.getStartFrameUrl(), plate.getEndFrameUrl())
                ).flatMap(List::stream)
                .filter(StringUtils::isNotBlank)
                .map(url -> {
                    String[] urlArr = url.split("/");
                    String filename = urlArr[urlArr.length - 1];
                    return IMAGE_DIR + File.separator + filename;
                }).toList();
        for (String frameName : frameNames) {
            Thread.ofVirtual().start(() -> {
                File file = new File(frameName);
                if (file.exists()) {
                    boolean t = file.delete();
                    if (t) {
                        log.info("删除帧图片成功: " + frameName);
                    } else {
                        log.info("删除帧图片失败: " + frameName);
                    }
                }
            });
        }
    }

    @Override
    public List<PlaceTrajectoryDto> placeFrameImgList(String caseId, String tagRemark) throws Exception {
        List<PlaceTrajectoryDto> lists = new ArrayList<>();
        // 获取当前代理对象
        LegaVideoClipServiceImpl proxy = (LegaVideoClipServiceImpl) AopContext.currentProxy();
        // 先查询所有的tag
        LambdaQueryWrapper<LegaVideoClipEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(LegaVideoClipEntity::getCaseId, caseId).eq(LegaVideoClipEntity::getTagRemark, tagRemark);
        List<LegaVideoClipEntity> list = proxy.list(queryWrapper);
        // 对list中的车牌号做去重，返回车牌集合
        Set<String> plateSet = list.stream().map(LegaVideoClipEntity::getPlate).collect(Collectors.toSet());
        for (String plate : plateSet) {
            List<PlaceMapDto> placeMapDtos = proxy.placeFrameImg(caseId, plate);
            PlaceTrajectoryDto placeTrajectoryDto = new PlaceTrajectoryDto(plate, placeMapDtos);
            lists.add(placeTrajectoryDto);
        }
        return lists;
    }

}
