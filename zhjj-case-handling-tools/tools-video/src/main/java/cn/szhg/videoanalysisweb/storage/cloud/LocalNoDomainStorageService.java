package cn.szhg.videoanalysisweb.storage.cloud;


import cn.hutool.core.io.FileUtil;
import cn.szhg.videoanalysisweb.utils.video.VideoUtils;
import lombok.extern.slf4j.Slf4j;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;

/**
 * 本地文件存储 不用域名
 *
 * @author : smalljop
 * @since : 2018-10-18 14:01
 */
@Slf4j
public class LocalNoDomainStorageService extends OssStorageService {
    /**
     * 默认上传目录*
     */
    private final String defaultUserDir = "user.dir";

    public LocalNoDomainStorageService(OssStorageConfig config) {
        this.config = config;
    }


    //fixme:默认上传路径
    @Override
    public String upload(InputStream inputStream, String path) throws Exception {
        String filePath = System.getProperty(defaultUserDir) + File.separator + config.getUploadFolder() + File.separator + path;
        File file = FileUtil.file(filePath);


        //目录是否存在
        log.info("文件上传路径3：{}", file.getAbsolutePath());
        if (!FileUtil.exist(file.getParent())) {
            FileUtil.mkdir(file.getParent());
        }
        log.info("文件上传路径4");
        FileUtil.writeFromStream(inputStream, file);
        String imageUrl = (file.getAbsolutePath()).substring(0,file.getAbsolutePath().length()-4) + ".jpg";
        log.info(file.getAbsolutePath());
        log.info(imageUrl);
        VideoUtils.fetchFrame(file.getAbsolutePath(),imageUrl);
        return filePath;
    }

    @Override
    public String upload(byte[] data, String path) {
        String filePath = config.getUploadFolder() + File.separator + path;
        File file = FileUtil.file(filePath);
        //目录是否存在
        if (!FileUtil.exist(file.getParent())) {
            FileUtil.mkdir(file.getParent());
        }
        FileUtil.writeBytes(data, file);
        return filePath;
    }

    /**
     * 下载文件
     *
     * @param url 文件地址
     * @return 文件
     */
    @Override
    public InputStream downloadInputStream(String url) {
        log.info("文件下载路径 download {} ", url);
        return new ByteArrayInputStream(FileUtil.readBytes(url));
    }

    @Override
    public void delete(String path) {
        if (path.startsWith(config.getDomain())) {
            path = path.replace(config.getDomain(), "");
        }
        if (!path.startsWith(System.getProperty(defaultUserDir) + File.separator + config.getUploadFolder())) {
            path = System.getProperty("user.dir") + File.separator + config.getUploadFolder() + File.separator + path;
        }
        log.info("文件删除路径 delete {} ", path);
        FileUtil.del(path);
    }
}
