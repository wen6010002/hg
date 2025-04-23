//package cn.szhg.videoanalysisweb.storage;
//
//import org.springframework.core.io.Resource;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.InputStream;
//
///**
// * 上传服务接口
// *
// * @author L.K.
// * @since 2022-12-12
// */
//public interface UploadService {
//    /**
//     * 上传文件
//     *
//     * @param file 文件
//     * @param isDir       是否为文件夹
//     * @param pathItems   文件路径,（当isDir为false,最后一个为文件名)
//     * @return
//     */
//    String upload(MultipartFile file, boolean isDir, String... pathItems);
//
//    /**
//     * 上传文件
//     *
//     * @param inputStream 文件输入流
//     * @param isDir       是否为文件夹
//     * @param pathItems   文件路径,（当isDir为false,最后一个为文件名)
//     */
//    String upload(InputStream inputStream,boolean isDir, String... pathItems);
//
//
//    /**
//     * 获取文件路径
//     *
//     * @param pathItems 文件路径,最后一个为文件名
//     * @return 文件路径
//     */
//    String getFilePath(String... pathItems);
//
//    /**
//     * 获取文件路径
//     *
//     * @param dirItems 文件名
//     * @return 文件路径
//     */
//    String getDirPath(String... dirItems);
//
//    /**
//     * 获取文件输入流
//     *
//     * @param pathItems 文件路径,最后一个为文件名
//     * @return 文件输入流
//     */
//    InputStream getInputStream(String... pathItems);
//
//    /**
//     * 获取文件资源响应实体（自动设置缓存、Content-Type）
//     *
//     * @param pathItems 文件路径,最后一个为文件名
//     * @return 文件资源
//     */
//    ResponseEntity<Resource> getResponseEntity(String... pathItems);
//
//    /**
//     * 删除文件 或 文件夹
//     *
//     * @param pathItems 文件路径,最后一个为文件名
//     * @return 是否成功
//     */
//    boolean remove(String... pathItems);
//
//
//}
