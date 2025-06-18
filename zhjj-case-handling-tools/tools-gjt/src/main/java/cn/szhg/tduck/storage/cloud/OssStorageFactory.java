package cn.szhg.tduck.storage.cloud;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.constant.RedisKeyConstants;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.common.util.JsonUtils;
import cn.szhg.tduck.common.util.SpringContextUtils;
import cn.szhg.tduck.storage.enums.OssTypeEnum;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


import static cn.szhg.tduck.common.constant.ConfigConstants.FILE_ENV_CONFIG;

@Slf4j
@RequiredArgsConstructor
public final class OssStorageFactory {
    private static final String CONFIG_KEY = StrUtil.format(RedisKeyConstants.ENV_CONFIG, FILE_ENV_CONFIG);

    @Getter
    private static OssStorageService storageService;
    @Getter
    private static OssStorageConfig config;


    static {
        build();
    }

    public static synchronized void build() {
        //todo 限制文件上传大小，可以在本地缓存的config中配置文件的大小
        OssStorageConfig config = JsonUtils.jsonToObj(
                SpringContextUtils.getBean(CaffeineUtils.class).get(RedisKeyConstants.REDIS_DIRECTORY + CONFIG_KEY, String.class), OssStorageConfig.class);
        if (ObjectUtil.isNull(config)) {
            return;
        }

        // 只使用本地存储
        storageService = new LocalNoDomainStorageService(config);
//        if (config.getOssType() == OssTypeEnum.QINIU) {
//            storageService = new QiniuCloudStorageService(config);
//        } else if (config.getOssType() == OssTypeEnum.ALIYUN) {
//            storageService = new AliyunOssStorageService(config);
//        } else if (config.getOssType() == OssTypeEnum.UPYUN) {
//            storageService = new UpyunStorageService(config);
//        } else if (config.getOssType() == OssTypeEnum.LOCAL) {
//            storageService = new LocalStorageService(config);
//        } else if (config.getOssType() == OssTypeEnum.LOCAL_NO_DOMAIN) {
//            storageService = new LocalNoDomainStorageService(config);
//        } else if (config.getOssType() == OssTypeEnum.S3) {
//            storageService = new S3StorageService(config);
//        } else if (config.getOssType() == OssTypeEnum.MINIO) {
//            storageService = new MinIoStorageService(config);
//        }
        log.info("更新存储配置完成:{}", JsonUtils.objToJson(config));
        OssStorageFactory.config = config;
    }

}
