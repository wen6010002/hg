package cn.szhg.tduck.storage.cloud;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.CharUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.constant.CommonConstants;
import org.springframework.stereotype.Service;


import java.io.InputStream;

/**
 * Oss基础客户端
 *
 * @author : smalljop
 * @since : 2018-10-18 13:57
 **/
public abstract           class OssStorageService {

    /**
     * oss配置
     */
    public OssStorageConfig config;


    /**
     * 文件上传
     *
     * @param is   文件
     * @param path 相对于存储系统的路径
     * @return 文件地址
     */
    public abstract String upload(InputStream is, String path);


    /**
     * 文件上传
     *
     * @param data 文件 上传路径
     * @param path 相对于存储系统的路径
     * @return 文件地址
     */
    public abstract String upload(byte[] data, String path);


    /**
     * 下载文件流
     *
     * @param url 文件地址
     * @return 文件流
     */
    public abstract InputStream downloadInputStream(String url);

    /**
     * 删除文件
     *
     * @param path 相对于存储系统的路径
     */
    public abstract void delete(String path);

    /**
     * 获取完整路径 包括前缀等
     *
     * @param filePath 文件1
     */
    public String fullPath(String filePath) {
        filePath = StrUtil.addPrefixIfNot(filePath, CommonConstants.URL_SEPARATOR);
        String prefixPath = StrUtil.emptyToDefault(config.getPrefixPath(), StrUtil.EMPTY);
        return prefixPath + filePath;
    }

    /**
     * 获取可访问链接
     *
     * @return url
     */
    public String getUrl(String filePath) {
        return config.getDomain() + StrUtil.addPrefixIfNot(fullPath(filePath), CommonConstants.URL_SEPARATOR);
    }

    /**
     * 获取可访问链接
     *
     * @return url
     */
    public String getUrlWithBucket(String filePath) {
        return config.getDomain() + CommonConstants.URL_SEPARATOR + config.getBucketName() + StrUtil.addPrefixIfNot(fullPath(filePath), CommonConstants.URL_SEPARATOR);
    }

    /**
     * 获取桶名和存储文件路径
     *
     * @return url
     */
    public String getBucketAndObjectFilePath(String filePath) {
        return config.getBucketName() + StrUtil.addPrefixIfNot(fullPath(filePath), CommonConstants.URL_SEPARATOR);
    }

    /**
     * 通过url切割出桶名
     *
     * @param url 存储路径
     * @return 桶名bucket
     */
    public String getBucketNameByUrl(String url) {
        if (StrUtil.isBlank(url)) {
            return null;
        }
        if (!url.contains(CommonConstants.URL_SEPARATOR)) {
            return null;
        }
        return url.substring(0, url.indexOf(CommonConstants.URL_SEPARATOR));
    }

    /**
     * 通过url切割出objectName
     *
     * @param url 存储路径
     * @return objectName
     */
    public String getObjectNameByUrl(String url) {
        if (StrUtil.isBlank(url)) {
            return null;
        }
        if (!url.contains(CommonConstants.URL_SEPARATOR)) {
            return null;
        }
        return url.substring(url.indexOf(CommonConstants.URL_SEPARATOR) + 1);
    }

    /**
     * 生成objectName
     *
     * @param originalFilename 文件原名
     * @return objectName
     */
    public String generateObjectName(String originalFilename) {
        String path = IdUtil.getSnowflakeNextIdStr() + "_" + IdUtil.simpleUUID() +
                CharUtil.DOT +
                FileUtil.extName(originalFilename);
        return path;
    }
}
