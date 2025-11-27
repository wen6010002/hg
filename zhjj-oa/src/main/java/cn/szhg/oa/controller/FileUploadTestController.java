package cn.szhg.oa.controller;

import cn.szhg.api.minio.data.response.UploadResponse;
import cn.szhg.api.minio.service.MinioFacadeService;
import cn.szhg.base.utils.MinioDirectUploader;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
public class FileUploadTestController {

    private final MinioFacadeService minioFacadeService;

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

        UploadResponse data = minioFacadeService.requestUploadUrl(bucket, fileName, uri, "19191000033333").getData();
        Boolean upload = MinioDirectUploader.upload(file, data.getUploadUrl());
        System.out.println(upload);
        return Result.success(data);
    }
}