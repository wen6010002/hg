package cn.szhg.videoanalysisweb.storage.cloud;


import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;


import cn.szhg.videoanalysisweb.domain.constant.RedisKeyConstants;
import cn.szhg.videoanalysisweb.storage.enums.OssTypeEnum;
import cn.szhg.videoanalysisweb.utils.JsonUtils;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import static cn.szhg.videoanalysisweb.domain.constant.ConfigConstants.FILE_ENV_CONFIG;


/**
 * 文件上传Factory todo 使用抽象工厂进行优化
 *
 * @author tduck
 */
@Slf4j
public final class OssStorageFactory {
    private static final String CONFIG_KEY = StrUtil.format(RedisKeyConstants.ENV_CONFIG, FILE_ENV_CONFIG);

    @Getter
    private static OssStorageService storageService;
    @Getter
    private static OssStorageConfig config;

    //在这里注入tduckUpload
    private static String envValue = "{\"domain\": \"http://localhost:9102\", \"ossType\": \"LOCAL_NO_DOMAIN\", \"endpoint\": \"http://8.142.85.222:8999\", \"bucketName\": \"video\", \"accessKeyId\": \"ai4efJcdU3IrR5jFQNrf\", \"uploadFolder\": \"tduckUpload\", \"accessKeySecret\": \"vyZaimc9zjpuf6Igo1bACnU5g00CrTHVmoHGc4eD\"}";

    static {
        build();
    }

    public static synchronized void build() {
//        RedisTemplate redisTemplate = new RedisTemplate();
//        RedisUtils redisUtils = new RedisUtils(redisTemplate);
//        OssStorageConfig config = JsonUtils.jsonToObj(redisUtils.get(RedisKeyConstants.REDIS_DIRECTORY + CONFIG_KEY, String.class), OssStorageConfig.class);
        OssStorageConfig config = JsonUtils.jsonToObj(envValue, OssStorageConfig.class);


        if (ObjectUtil.isNull(config)) {
            return;
        }
        if (config.getOssType() == OssTypeEnum.LOCAL) {
            storageService = new LocalStorageService(config);
        } else if (config.getOssType() == OssTypeEnum.LOCAL_NO_DOMAIN) {
            storageService = new LocalNoDomainStorageService(config);
        }
        log.info("更新存储配置完成:{}", JsonUtils.objToJson(config));
        OssStorageFactory.config = config;
    }

}
