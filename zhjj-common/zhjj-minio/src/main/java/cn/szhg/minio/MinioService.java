package cn.szhg.minio;

import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

public interface MinioService {
    /**
     * 上传文件
     *
     * @param file 文件
     * @return 文件名
     * @throws Exception 上传异常
     */
    String put(MultipartFile file) throws Exception;

    /**
     * 获取文件
     *
     * @param fileName 文件名
     * @return 文件流
     * @throws Exception 获取异常
     */
    InputStream get(String fileName) throws Exception;

    /**
     * 获取文件
     *
     * @param fileName 文件名
     * @throws Exception 删除异常
     */
    ResponseEntity<Resource> download(String fileName) throws Exception;

    /**
     * 上传文件
     *
     * @param bucketName bucket
     * @param fileName   文件名
     * @param file       文件
     * @throws Exception 上传异常
     */
    void put(String bucketName, String fileName, MultipartFile file) throws Exception;

    /**
     * 上传文件
     *
     * @param bucketName  bucket
     * @param fileName    文件名
     * @param inputStream 数据流
     * @param size        文件大小
     * @throws Exception 上传异常
     */
    void put(String bucketName, String fileName, InputStream inputStream, int size) throws Exception;

    /**
     * 下载文件
     *
     * @param bucketName bucket
     * @param fileName   文件名
     * @return 数据流
     * @throws Exception 下载异常
     */
    InputStream get(String bucketName, String fileName) throws Exception;

    /**
     * 删除文件
     *
     * @param bucketName bucket
     * @param fileName   文件名
     * @throws Exception 删除异常
     */
    void remove(String bucketName, String fileName) throws Exception;
}
