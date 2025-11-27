package cn.szhg.minio.controller;


import cn.szhg.api.minio.data.response.UploadResponse;
import cn.szhg.base.utils.MinioDirectUploader;
import cn.szhg.minio.unit.MinioUtil;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


/**
 *
 * @author skipper
 * &#064;description  minio 上传下载文件
 * &#064;date  2025/8/28 10:26
 **/

@Slf4j
@RestController
@RequestMapping("/minio")
@RequiredArgsConstructor
public class MinioController {

    private final MinioUtil minioUtil;


    /**
     * 测试文件上传接口
     *
     * @param file   用户上传的文件
     * @param bucket MinIO 桶名（可选，默认 "test"）
     * @param uri    存储路径前缀（可选，如 "user/avatar"）
     * @return 上传结果（含文件 ID 和访问路径）
     */
    @PostMapping("/upload")
    public Result<?> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "bucket") String bucket,
            @RequestParam(value = "fileName") String fileName,
            @RequestParam(value = "uri") String uri) {

        UploadResponse data = minioUtil.requestUploadUrl(bucket, fileName, uri, 111L);
        Boolean upload = MinioDirectUploader.upload(file, data.getUploadUrl());
        System.out.println(upload);
        return Result.success(data);
    }

//
//    /**
//     *  单文件下载
//     * @param fileName 文件
//     * @param bucketName  桶名
//     */
//    @GetMapping("/download")
//    // @LogRecord
//    public void download(@RequestParam(value = "fileName") String fileName,
//                         @RequestParam(value = "bucketName") String bucketName,
//                         @RequestParam(value = "uri") String uri,
//                         HttpServletResponse response) {
//        minioUtil.fileDownload(fileName, bucketName,uri, response);
//    }


    /**
     *  获取预览路径
     * @param fileName 文件
     * @param bucketName  桶名
     */
    @GetMapping("/getPreviewUrl")
    public Result<String> getPreviewUrl(@RequestParam(value = "fileName") String fileName,
                                        @RequestParam(value = "bucketName") String bucketName,
                                        @RequestParam(value = "uri") String uri) {
        String response = null;
        try {
            response = minioUtil.getPreviewUrl(fileName,uri, bucketName);
        } catch (Exception e) {
            log.error("获取预览链接失败" + e);
            return Result.error("500","获取预览链接失败");
        }
        return  Result.success(response);
    }


    /**
     * 删除文件
     * @param fileId 文件Id
     */
    @PostMapping("/remove/{fileId}")
    public Result<?> deleteFile(@PathVariable String fileId) {
        return Result.success(minioUtil.removeObject(fileId));
    }

    /**
     * 生成文件下载链接（预签名URL）
     *
     * @param bucketName 桶名
     * @param fileName 文件名
     * @param uri 路径
     * @return 下载链接
     * @throws Exception 生成失败时抛出异常
     */
    @GetMapping("/getDownloadUrl")
    public Result<?> generateDownloadUrl(@RequestParam(value = "bucketName")String bucketName,
                                      @RequestParam(value = "fileName")String fileName,
                                      @RequestParam(value = "uri")  String uri){
        // 生成预签名URL，默认有效期1天
        if (uri == null){
            uri = "";
        }
        if(fileName == null || fileName.isEmpty())return Result.error("500", "生成下载链接失败！文件名不能为空");
        if(bucketName == null || bucketName.length() < 3 || bucketName.length() > 63)return Result.error("500", "生成下载链接失败！bucketName长度小于3或大于63");
        fileName = uri + fileName;
        return Result.success(minioUtil.getDownloadObjectUrl(bucketName, fileName));
    }


    /**
     * 是否存在
     *
     * @param bucketName 桶名
     * @param fileName 文件名
     * @param uri 路径
     * @return 是否存在
     */
    @GetMapping("/isExist")
    public Result<?> isExist(@RequestParam(value = "bucketName")String bucketName,
                             @RequestParam(value = "fileName")String fileName,
                             @RequestParam(value = "uri")  String uri) {
        return Result.success(minioUtil.isExist(bucketName, fileName, uri));
    }

}
