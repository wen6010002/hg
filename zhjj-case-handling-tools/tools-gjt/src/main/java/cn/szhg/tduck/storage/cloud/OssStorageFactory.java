package cn.szhg.tduck.storage.cloud;


import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;

import cn.szhg.tduck.common.constant.RedisKeyConstants;
import cn.szhg.tduck.common.util.JsonUtils;
import cn.szhg.tduck.common.util.SpringContextUtils;
import cn.szhg.tduck.storage.enums.OssTypeEnum;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import static cn.szhg.tduck.common.constant.ConfigConstants.FILE_ENV_CONFIG;


/**
 * 文件上传Factory
 *
 * @author tduck
 */
@Slf4j
@RequiredArgsConstructor
public final class OssStorageFactory {
    private static final String CONFIG_KEY = StrUtil.format(RedisKeyConstants.ENV_CONFIG, FILE_ENV_CONFIG);

    @Getter
    private static OssStorageService storageService;
    @Getter
    private static OssStorageConfig config;

   // private final CaffeineUtils caffeineUtils;

    static {
        build();
    }

    public static synchronized void build() {
        //todo 限制文件上传大小，可以在本地缓存的config中配置文件的大小

//        OssStorageConfig config = JsonUtils.jsonToObj(
//                SpringContextUtils.getBean(CaffeineUtils.class).get(RedisKeyConstants.REDIS_DIRECTORY + CONFIG_KEY, String.class), OssStorageConfig.class);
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
