package cn.szhg.tduck.common.constant;

/**
 * @description: redis key常量
 * @author: smalljop
 * @create: 2020-02-12 22:34
 **/
public interface CacheConstants {

    /**
     * redis的目录，方便与其他系统的redis存储区分*
     */
    String REDIS_DIRECTORY = "cn.szhg.tduck.treasure-redis-file:";

    /**
     * 系统环境配置
     */
    String ENV_CONFIG = "config:env:{}";

    /**
     * 处理器名称
     */
    String HANDLER_NAME = "handleName";

    /**
     * redis消息通道名称
     */
    String REDIS_TOPIC_NAME = "redis:topic";

    /**
     * 是否开启全局过滤规则
     */
    String GLOBAL_CONDITIONS = "global:conditions";

    /**
     * 是否开启全局过滤规则
     */
    String GLOBAL_CONDITIONS_FLAG = "global:conditions:flag";

    /**
     * 共同交易对手列表
     */
    String JOINT_TRANSACTION_CACHE_KEY = "redis:topic";


}
