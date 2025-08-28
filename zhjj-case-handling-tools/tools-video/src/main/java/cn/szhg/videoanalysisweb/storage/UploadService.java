package cn.szhg.videoanalysisweb.storage;

import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

/**
 * 上传服务接口
 *
 * @author L.K.
 * @since 2022-12-12
 */
public interface UploadService {
    /**
     * 上传文件
     *
     * @param file     文件
     * @param filePath 文件地址（相对）
     * @return 文件名称
     */
    String upload(MultipartFile file, String filePath) throws IOException;

    /**
     * 上传文件
     *
     * @param inputStream 文件输入流
     * @param filePath    文件地址（相对）
     * @return 文件名称
     */
    String upload(InputStream inputStream, String filePath);

    /**
     * 获取远程地址
     *
     * @return 文件名称
     */
    String getRemoteUrl();

    /**
     * 获取远程地址
     *
     * @param filePath 文件地址(相对地址)
     * @return 文件名称
     */
    String getRemoteUrl(String filePath);

    /**
     * 获取文件路径
     */
    String getUploadPath(String filePath);

    /**
     * 获取文件上传地址
     *
     * @return 目录路径
     */
    String getUploadPath();

    /**
     * 获取文件输入流
     *
     * @param filePath 文件地址
     * @return 文件输入流
     */
    InputStream getInputStream(String filePath);

    /**
     * 获取文件资源响应实体（自动设置缓存、Content-Type）
     *
     * @param filePath 路径地址
     * @return 文件资源
     */
    ResponseEntity<Resource> getResponseEntity(String filePath);

    /**
     * 获取随机文件名
     */
    String getRandomFileName(String extension);

    /**
     * 删除文件夹
     *
     * @param path 模块
     * @return 是否成功
     */
    boolean remove(String path);

}
