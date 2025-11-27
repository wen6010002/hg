package cn.szhg.api.minio.service;

import cn.szhg.api.minio.data.response.UploadResponse;
import cn.szhg.base.response.SingleResponse;

/**
 * MinIO文件服务Facade接口
 * 
 * @author skipper
 * @since 2025-09-04
 */
public interface MinioFacadeService {

    /**
     * 获取文件预览路径
     * 
     * @param fileName 文件名
     * @param bucketName 桶名称
     * @param uri 文件路径
     * @return 预览URL
     */
    SingleResponse<String> getPreviewUrl(String fileName, String bucketName, String uri);

    /**
     * 获取文件下载路径
     * 
     * @param fileName 文件名
     * @param bucketName 桶名称
     * @param uri 文件路径
     * @return 下载URL
     */
    SingleResponse<String> getDownloadUrl(String fileName, String bucketName, String uri);

    /**
     * 是否存在
     *
     * @param bucketName 桶名
     * @param fileName 文件名
     * @param uri 路径
     * @return 是否存在
     */
    SingleResponse<Boolean> isExist(String bucketName, String fileName, String uri);

    /**
     * 上传文件
     * @param originalFileName 文件名
     * @param bucketName 桶名
     * @param uri 路径
     * @param mainId 主表Id
     * @return 上传响应
     */
    SingleResponse<UploadResponse> requestUploadUrl(String bucketName, String originalFileName, String uri, Long mainId);
}