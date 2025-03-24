package cn.szhg.cache.config;

import com.alicp.jetcache.anno.config.EnableMethodCache;
import org.springframework.context.annotation.Configuration;

/**
 * 缓存配置
 *
 * @author szdx Hollis
 */
@Configuration
@EnableMethodCache(basePackages = "cn.szhg")
public class CacheConfiguration {

}
