package cn.szhg.videoanalysisweb.storage.cloud;


import cn.hutool.core.io.FileUtil;
import cn.hutool.http.HttpUtil;

import cn.szhg.videoanalysisweb.domain.constant.CommonConstants;
import cn.szhg.videoanalysisweb.utils.video.VideoUtils;
import lombok.extern.slf4j.Slf4j;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;

/**
 * 本地文件存储
 *
 * @author : smalljop
 * @since : 2018-10-18 14:01
 */
@Slf4j
public class LocalStorageService extends OssStorageService {

    public LocalStorageService(OssStorageConfig config) {
        this.config = config;
    }

    @Override
    public String upload(InputStream inputStream, String path) throws Exception {
        File file = FileUtil.file(config.getUploadFolder() + CommonConstants.URL_SEPARATOR + path);
        String imageUrl = file.getAbsolutePath().substring(0,path.length()-4) + ".jpg";
        VideoUtils.fetchFrame(file.getAbsolutePath(),imageUrl);
        log.info(file.getAbsolutePath());
        log.info(imageUrl);
        //目录是否存在
        log.info("文件上传路径1：{}", file.getAbsolutePath());
        if (!FileUtil.exist(file.getParent())) {
            FileUtil.mkdir(file.getParent());
        }
        log.info("文件上传路径2：{}", file.getAbsolutePath());
        FileUtil.writeFromStream(inputStream, file);
        return getUrl(path);
    }

    @Override
    public String upload(byte[] data, String path) {
        File file = FileUtil.file(config.getUploadFolder() + CommonConstants.URL_SEPARATOR + path);
        //目录是否存在
        if (!FileUtil.exist(file.getParent())) {
            FileUtil.mkdir(file.getParent());
        }
        FileUtil.writeBytes(data, file);
        return config.getDomain() + CommonConstants.URL_SEPARATOR + path;
    }

    /**
     * 下载文件
     *
     * @param url 文件地址
     * @return 文件
     */
    @Override
    public InputStream downloadInputStream(String url) {
        final ByteArrayOutputStream output = new ByteArrayOutputStream();
        HttpUtil.download(url, output, false);
        return new ByteArrayInputStream(output.toByteArray());
    }

    @Override
    public void delete(String path) {
        if (path.startsWith(config.getDomain())) {
            path = path.replace(config.getDomain(), "");
        }
        FileUtil.del(config.getUploadFolder() + File.separator + path);
    }
}
