package cn.szhg.minio.controller;


import cn.szhg.api.minio.data.response.UploadResponse;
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
     * @param file 文件对象
     * @param bucketName 桶名称
     * @param uri 文件路径 /2025/
     * @return UploadResponse
     */
    @PostMapping("/upload")
    public Result<?> minioUpload(@RequestParam(value = "file") MultipartFile file,
                                 @RequestParam(value = "bucketName") String bucketName,
                                 @RequestParam(value = "uri") String uri) {
        UploadResponse response = null;
        try {
            response = minioUtil.uploadFile(file, bucketName,uri);
        } catch (Exception e) {
            log.error("上传失败", e);
            return Result.error("500","上传失败");
        }
        return Result.success(response);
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
     * @param fileName 文件
     * @param bucketName  桶名
     */
    @GetMapping("/remove")
    public Result<?> deleteFile(@RequestParam(value = "fileName") String fileName,
                                @RequestParam(value = "bucketName") String bucketName,
                                @RequestParam(value = "uri") String uri) throws  Exception {
        return Result.success(minioUtil.removeObject(fileName,uri, bucketName));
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
