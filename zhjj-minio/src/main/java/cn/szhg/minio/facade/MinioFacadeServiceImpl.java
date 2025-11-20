package cn.szhg.minio.facade;

import cn.szhg.api.minio.data.response.UploadResponse;
import cn.szhg.api.minio.service.MinioFacadeService;
import cn.szhg.base.response.SingleResponse;
import cn.szhg.minio.unit.MinioUtil;
import cn.szhg.rpc.facade.Facade;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

/**
 * MinIO文件服务Facade实现
 * 
 * @author jinwuang
 * @since 2025-09-04
 */
@Slf4j
@Service
@Facade
@RequiredArgsConstructor
@DubboService(version = "1.0.0", interfaceClass = MinioFacadeService.class)
public class MinioFacadeServiceImpl implements MinioFacadeService {

    private final MinioUtil minioUtil;

    @Override
    public SingleResponse<String> getPreviewUrl(String fileName, String bucketName, String uri) {
        try {
            if (fileName == null || fileName.isEmpty()) {
                return SingleResponse.fail("500", "文件名不能为空");
            }
            if (bucketName == null || bucketName.length() < 3 || bucketName.length() > 63) {
                return SingleResponse.fail("500", "bucketName长度必须在3-63之间");
            }
            
            String previewUrl = minioUtil.getPreviewUrl(fileName, uri, bucketName);
            return SingleResponse.of(previewUrl);
        } catch (Exception e) {
            log.error("获取预览链接失败：", e);
            return SingleResponse.fail("500", "获取预览链接失败：" + e.getMessage());
        }
    }

    @Override
    public SingleResponse<String> getDownloadUrl(String fileName, String bucketName, String uri) {
        try {
            if (fileName == null || fileName.isEmpty()) {
                return SingleResponse.fail("500", "文件名不能为空");
            }
            if (bucketName == null || bucketName.length() < 3 || bucketName.length() > 63) {
                return SingleResponse.fail("500", "bucketName长度必须在3-63之间");
            }
            
            if (uri == null) {
                uri = "";
            }
            String fullFileName = uri + fileName;
            String downloadUrl = minioUtil.getDownloadObjectUrl(bucketName, fullFileName);
            
            if (downloadUrl == null) {
                return SingleResponse.fail("500", "生成下载链接失败");
            }
            
            return SingleResponse.of(downloadUrl);
        } catch (Exception e) {
            log.error("获取下载链接失败：", e);
            return SingleResponse.fail("500", "获取下载链接失败：" + e.getMessage());
        }
    }

    @Override
    public SingleResponse<Boolean> isExist(String bucketName, String fileName, String uri) {
        return SingleResponse.of(minioUtil.isExist(bucketName, fileName, uri));
    }

    @Override
    public SingleResponse<UploadResponse> uploadFile(MultipartFile file, String bucketName, String uri){
        UploadResponse response = null;
        try {
            response = minioUtil.uploadFile(file, bucketName,uri);
        } catch (Exception e) {
            log.error("上传失败", e);
        }
        return SingleResponse.of(response);
    }
}