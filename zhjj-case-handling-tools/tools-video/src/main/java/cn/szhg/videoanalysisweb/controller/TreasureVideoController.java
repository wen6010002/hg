package cn.szhg.videoanalysisweb.controller;


import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.CharUtil;
import cn.hutool.core.util.IdUtil;
import cn.szhg.videoanalysisweb.domain.constant.VideoModuleConstant;
import cn.szhg.videoanalysisweb.storage.UploadService;
import cn.szhg.videoanalysisweb.yolo.domain.Onnx;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import cn.szhg.videoanalysisweb.domain.entity.TreasureVideoEntity;
import cn.szhg.videoanalysisweb.domain.enums.TreasureVideoStatusEnum;
import cn.szhg.videoanalysisweb.result.Result;
import cn.szhg.videoanalysisweb.service.LegaVideoClipService;
import cn.szhg.videoanalysisweb.service.TreasureVideoService;
import cn.szhg.videoanalysisweb.utils.PageUtils;
import cn.szhg.videoanalysisweb.utils.QueryWrapUtils;
import cn.szhg.videoanalysisweb.utils.video.VideoUtils;
import jakarta.annotation.PostConstruct;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.tomcat.util.http.fileupload.FileUtils;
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
import java.nio.file.StandardOpenOption;
import java.util.*;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/tduck-api/treasure/video")
public class TreasureVideoController {


    private final TreasureVideoService treasureVideoService;

    private final LegaVideoClipService legaVideoClipService;

    private final UploadService uploadService;

    private String tempUploadDir;

    private String finalUploadDir;

    @PostConstruct
    public void init() {
        // 创建临时目录
        tempUploadDir=uploadService.getUploadPath(VideoModuleConstant.CHUNK_TEMP_DIR);
        File tempDir = new File(tempUploadDir);
        if (!FileUtil.exist(tempDir)) {
            FileUtil.mkdir(tempUploadDir);
        }

        // 创建最终目录
        finalUploadDir=uploadService.getUploadPath(VideoModuleConstant.VIDEO_MODULE);
        File finalDir = new File(finalUploadDir);
        if (!FileUtil.exist(finalDir)) {
            FileUtil.mkdir(finalUploadDir);
        }
    }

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
            String videoName = str + CharUtil.DOT + FileUtil.extName(file.getOriginalFilename());
            String videoPath = uploadService.upload(file, VideoModuleConstant.VIDEO_MODULE + "/" + videoName);
            log.info("视频上传地址:{}", videoPath);
            String imageName = str + CharUtil.DOT + "jpg";
            String imagePath = uploadService.getUploadPath(VideoModuleConstant.VIDEO_MODULE + "/" + imageName);
            VideoUtils.fetchFrame(videoPath, imagePath);
            log.info("第一帧图片上传地址:{}", imagePath);

            File imageFile = new File(imagePath);
            // 创建Resource对象
            Resource resource = new UrlResource(imageFile.toURI());
            // 获取视频时长
            double videoDuration = VideoUtils.getVideoDuration(videoPath);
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

    // 检查文件是否已存在
    @PostMapping("/check")
    public ResponseEntity<?> checkFile(@RequestBody FileCheckRequest request) {
        File finalFile = new File(finalUploadDir, request.getFilename());
        if (finalFile.exists() && finalFile.length() == request.getSize()) {
            return ResponseEntity.ok().body(Map.of("exist", true));
        }

        // 检查是否有部分上传的分片
        File tempDir = new File(tempUploadDir, request.getMd5());
        boolean hasChunks = tempDir.exists() && tempDir.isDirectory() && tempDir.listFiles().length > 0;

        Map<String, Object> response = new HashMap<>();
        response.put("exist", false);
        response.put("uploadedChunks", hasChunks ? tempDir.listFiles().length : 0);
        return ResponseEntity.ok(response);
    }

    // 上传分片
    @PostMapping("/chunk")
    public ResponseEntity<?> uploadChunk(
            @RequestParam("file") MultipartFile file,
            @RequestParam("chunkNumber") int chunkNumber,
            @RequestParam("totalChunks") int totalChunks,
            @RequestParam("identifier") String identifier,
            @RequestParam("filename") String filename) throws IOException {

        // 创建临时目录
        File tempDir = new File(tempUploadDir, identifier);
        if (!tempDir.exists()) {
            tempDir.mkdirs();
        }

        // 保存分片
        File chunkFile = new File(tempDir, String.valueOf(chunkNumber));
        file.transferTo(chunkFile);

        return ResponseEntity.ok().build();
    }

    // 合并分片
    @PostMapping("/merge")
    public ResponseEntity<?> mergeChunks(@RequestBody MergeRequest request) throws Exception {

        File tempDir = new File(tempUploadDir, request.getMd5());
        // 使用 IdUtil.simpleUUID() 生成一个简单的 UUID
        String str = IdUtil.simpleUUID();
        // 获取文件拓展名称
        String videoName = str + CharUtil.DOT + FileUtil.extName(request.getFilename());
        String videoPath= finalUploadDir + "/" + videoName;
        File finalFile = new File(videoPath);

        // 确保目标目录存在
        if (!finalFile.getParentFile().exists()) {
            finalFile.getParentFile().mkdirs();
        }

        // 合并文件
        if (finalFile.exists()) {
            finalFile.delete();
        }
        finalFile.createNewFile();

        // 按顺序合并所有分片
        for (int i = 1; i <= request.getChunks(); i++) {
            File chunkFile = new File(tempDir, String.valueOf(i));
            Files.write(finalFile.toPath(), Files.readAllBytes(chunkFile.toPath()), StandardOpenOption.APPEND);
            chunkFile.delete(); // 合并后删除分片
        }

        // 删除临时目录
        FileUtils.deleteDirectory(tempDir);

        String imageName = str + CharUtil.DOT + "jpg";
        String imagePath = finalUploadDir + "/" + imageName;
        VideoUtils.fetchFrame(videoPath, imagePath);
        log.info("第一帧图片上传地址:{}", imagePath);

        File imageFile = new File(imagePath);
        // 创建Resource对象
        Resource resource = new UrlResource(imageFile.toURI());
        // 获取视频时长
        double videoDuration = VideoUtils.getVideoDuration(videoPath);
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
        }else {
            return ResponseEntity.notFound().build();
        }
    }

    // 请求体类
    @Data
    public static class FileCheckRequest {
        private String filename;
        private String md5;
        private long size;

        // getters and setters
    }

    @Data
    public static class MergeRequest {
        private String filename;
        private String md5;
        private int chunks;

        // getters and setters
    }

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
//        onnx.readVideo("/mydir/44.mp4",25,20,);
        // C:\Users\10045\ff\ffmpeg-7.0.2-essentials_build\ffmpeg-7.0.2-essentials_build\bin
        return Result.success();
    }
}
