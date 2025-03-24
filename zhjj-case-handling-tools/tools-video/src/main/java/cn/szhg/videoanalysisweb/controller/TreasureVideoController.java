package cn.szhg.videoanalysisweb.controller;


import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.CharUtil;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import cn.szhg.videoanalysisweb.entity.LegaVideoClipEntity;
import cn.szhg.videoanalysisweb.entity.TreasureVideoEntity;
import cn.szhg.videoanalysisweb.enums.TreasureVideoStatusEnum;
import cn.szhg.videoanalysisweb.result.Result;
import cn.szhg.videoanalysisweb.service.LegaVideoClipService;
import cn.szhg.videoanalysisweb.service.TreasureVideoService;
import cn.szhg.videoanalysisweb.storage.cloud.OssStorageFactory;
import cn.szhg.videoanalysisweb.utils.LM;
import cn.szhg.videoanalysisweb.utils.PageUtils;
import cn.szhg.videoanalysisweb.utils.QueryWrapUtils;
import cn.szhg.videoanalysisweb.utils.video.VideoUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/tduck-api/treasure/video")
public class TreasureVideoController {
    @Value("${file-upload.dir-path}")
    private String dirPath;

    private final TreasureVideoService treasureVideoService;

    private final LegaVideoClipService legaVideoClipService;


    /**
     * 查询视频浓缩系统文件列表  (需要caseId)
     */
    @GetMapping("/page")
    public Result<?> queryPage(Page<TreasureVideoEntity> page, TreasureVideoEntity treasureVideo) {
        PageUtils.setPageOrderByParams(page, treasureVideo.getParams());
        return Result.success(treasureVideoService.page(page, QueryWrapUtils.toSimpleQuery(treasureVideo)));
    }


    /**
     * 查询视频浓缩系统文件列表  (需要caseId)
     */
    @GetMapping("/info")
    public Result<?> queryInfo(TreasureVideoEntity treasureVideo) {
        return Result.success(treasureVideoService.list(QueryWrapUtils.toSimpleQuery(treasureVideo)));
    }

    /**
     * 上传文件
     *
     * @param file 文件
     * @return url
     */
    @PostMapping("/upload")
    public ResponseEntity<?> commonUpload(@RequestParam("file") MultipartFile file) throws Exception {
        if (!file.isEmpty()) {
            // 使用 IdUtil.simpleUUID() 生成一个简单的 UUID
            String str = IdUtil.simpleUUID();
            // 获取文件拓展名称
            String path = str + CharUtil.DOT + FileUtil.extName(file.getOriginalFilename());
            String url = OssStorageFactory.getStorageService().upload(file.getInputStream(), path);
            url = url.replace(".mp4", ".jpg");
            File imageFile = new File(url);
            // 创建Resource对象
            Resource resource = new UrlResource(imageFile.toURI());
            // 获取视频时长
            double videoDuration = VideoUtils.getVideoDuration("/mydir/tduckUpload/" + path);
            String s = VideoUtils.formatDuration(videoDuration);

            if (resource.exists() || resource.isReadable()) {
                // 设置响应头
                HttpHeaders headers = new HttpHeaders();
                headers.add("Cache-Control", "no-cache, no-store, must-revalidate");
                headers.add("Pragma", s);
                headers.add("Expires", str);
//                // 设置响应体为图片资源，指定内容类型为图片
                return ResponseEntity.ok()
                        .headers(headers)
                        .contentType(MediaType.IMAGE_JPEG)
                        .body(resource);
//                return Result.success(IdUtil.simpleUUID() );
            }

//            上传后把文件逻辑删除，在确定上传后文件逻辑恢复，没有恢复的物理删除
            //return Result.success(url);//   C:\Users\16262\Desktop\video-analysis-system-back\tduckUpload\b9ad37f975464725bea1235b2808fa99.mp4
        }
        // 如果图片不存在或不可读，返回404
        return ResponseEntity.notFound().build();
        //return Result.failed("上传文件异常，请联系管理员");
    }

    private static final String UPLOAD_DIR = "uploads/";

    @PostMapping("/uploadChunk")
    public ResponseEntity<String> uploadChunk(@RequestParam("file") MultipartFile file,
                                              @RequestParam("chunkNumber") int chunkNumber,
                                              @RequestParam("totalChunks") int totalChunks,
                                              @RequestParam("identifier") String identifier) throws IOException {
        // 创建上传目录
        new File(UPLOAD_DIR).mkdirs();
        // 保存每个分片到指定位置
        Path filePath = Paths.get(UPLOAD_DIR, identifier + "_part_" + chunkNumber);
        Files.write(filePath, file.getBytes());
        // 检查是否所有分片都已上传
        if (isAllChunksUploaded(identifier, totalChunks)) {
            mergeChunks(identifier, totalChunks);
        }
        return ResponseEntity.ok("Chunk uploaded successfully");
    }


    private boolean isAllChunksUploaded(String identifier, int totalChunks) {
        for (int i = 1; i <= totalChunks; i++) {
            if (!new File(UPLOAD_DIR, identifier + "_part_" + i).exists()) {
                return false;
            }
        }
        return true;
    }

    private void mergeChunks(String identifier, int totalChunks) throws IOException {
        File mergedFile = new File(UPLOAD_DIR, identifier + "_merged");
        try (OutputStream fos = Files.newOutputStream(mergedFile.toPath())) {
            for (int i = 1; i <= totalChunks; i++) {
                Path partFilePath = Paths.get(UPLOAD_DIR, identifier + "_part_" + i);
                Files.copy(partFilePath, fos);
                partFilePath.toFile().delete(); // 删除单个分片文件
            }
        }
    }


    /**
     * 获取视频浓缩系统文件详细信息
     *
     * @param id 主键
     */
    @GetMapping(value = "/{id}")
    public Result<TreasureVideoEntity> getInfo(@PathVariable("id") String id) {
        return Result.success(treasureVideoService.getById(id));
    }

//    /**
//     * 新增视频浓缩系统文件
//     */
//    @PostMapping("/add")
//    public Result<Boolean> add( @RequestBody TreasureVideoEntity treasureVideo) {
//        treasureVideo.setCaseId(treasureVideo.getCaseId())
//                .setOcrLocation(treasureVideo.getOcrLocation())
//                .setFileName(treasureVideo.getName())
//                .setFilePath(treasureVideo.getUrl().replace(".\\", ""))
//                .setStatus(TreasureVideoStatusEnum.VIDEO_UPLOADED.getCode());
//        boolean saveResult = treasureVideoService.save(treasureVideo);
//        if (saveResult) {
//            treasureVideoService.asyncAnalysisVideo(treasureVideo.getCaseId());
//        }
//        return Result.success(saveResult);
//    }

    /**
     * 修改视频浓缩系统文件
     */
    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody TreasureVideoEntity treasureVideo) {
        return Result.success(treasureVideoService.updateById(treasureVideo));
    }

//    /**
//     * 删除视频浓缩系统文件
//     *
//     * @param ids 主键串
//     */
//    @GetMapping("/delete/{ids}")
//    public Result<Boolean> delete(@PathVariable List<String> ids) {
//        return Result.success(treasureVideoService.batchDeleteVideoAndFile(ids));
//    }

//    /**
//     * 【数据上传】批量新增视频浓缩系统文件  (需要caseId)
//     */
//    @PostMapping("/batch/add")
//    public Result<Boolean> batchAdd( @RequestBody TreasureCaseEntity treasureCase) throws Exception {
//        if (treasureCase.getFileList().isEmpty()) {
//            return Result.success(false, "文件数量为0");
//        }
//        System.out.println("fileList==>" + treasureCase.getFileList().size());
//        treasureVideoService.batchAddVideoWithCase(treasureCase.getFileList(), treasureCase.getCaseId());
//        treasureVideoService.asyncAnalysisVideo(treasureCase.getCaseId());
//        return Result.success(true);
//    }

    /**
     * 【重置】把文件状态恢复成 status=0;transformStatus=0
     *
     * @param ids 主键串
     */
    @PostMapping("/reset/{ids}")
    public Result<?> resetData(@PathVariable List<String> ids) {
        if (CollectionUtil.isEmpty(ids)) {
            return Result.failed("没有数据可重置");
        }
        boolean result = treasureVideoService.update(new TreasureVideoEntity() {{
            setStatus(TreasureVideoStatusEnum.VIDEO_UPLOADED.getCode());
        }}, Wrappers.<TreasureVideoEntity>lambdaQuery().in(TreasureVideoEntity::getId, ids));
        return Result.success(result);
    }

    @GetMapping("/test")
    public Result<?> videoTest() throws Exception {
        String path = "/mydir/tduckUpload/st/";
        String[] dateLoc = new String[]{"0.02", "0.03", "0.20", "0.1"};
        String[] timeLoc = new String[]{"0.30", "0.03", "0.11", "0.1"};
        String[] coordLoc = new String[]{"0", "0.9", "0.92", "0.10"};
        LM mylm = new LM();

        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        //1. 查询videoId和对应的文件夹
        List<TreasureVideoEntity> videoList = treasureVideoService.lambdaQuery().eq(TreasureVideoEntity::getCreateBy, "creator_id_1").list();
        for (TreasureVideoEntity video : videoList) {
            String videoId = video.getId();
            System.out.println("filePath：" + video.getFilePath());
            Double frameRate = Double.valueOf(video.getFrameRate());
            String filePath = video.getFilePath();
            String[] splic = filePath.split("/");
            if (splic.length < 2) continue;
            String fileName = path + splic[splic.length - 1];
            System.out.println("fileName==>" + fileName);

            //获取第一帧的时间
            String s = mylm.analysisVideo(fileName, "0", dateLoc, timeLoc, coordLoc);
            System.out.println("接收到返回的字符串：" + s);
            String[] dataSplit = s.split(",");
            if (dataSplit.length < 3) continue;
            String timeStr = dataSplit[2];
            LocalTime time = LocalTime.parse(timeStr, timeFormatter);

            //获取每一帧对应的时间
            List<LegaVideoClipEntity> videoClipList = legaVideoClipService.lambdaQuery()
                    .eq(LegaVideoClipEntity::getVideoId, videoId)
                    .list();
            System.out.println("videoClipList==>" + videoClipList.size());

            for (LegaVideoClipEntity videoClip : videoClipList) {
                long startFrame = Long.parseLong(videoClip.getStartFrame());
                long endFrame = Long.parseLong(videoClip.getEndFrame());
                LocalTime startTime = time.plusSeconds((long) (startFrame / frameRate));
                LocalTime endTime = time.plusSeconds((long) (endFrame / frameRate));
                videoClip.setStartTime(startTime.format(timeFormatter))
                        .setEndTime(endTime.format(timeFormatter));
            }
            if (!videoClipList.isEmpty()) {
                // 更新时间
                legaVideoClipService.updateBatchById(videoClipList);
            }

        }

        return Result.success();
    }
}
