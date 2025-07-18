//package cn.szhg.tduck.system.service.impl;
//
//
//import cn.szhg.tduck.system.service.ConfigCacheService;
//
//import java.util.concurrent.TimeUnit;
//
//import com.anji.captcha.util.StringUtils;
//import org.springframework.stereotype.Service;
//
//import java.util.Map;
//import java.util.concurrent.ConcurrentHashMap;
//import java.util.concurrent.Executors;
//import java.util.concurrent.ScheduledExecutorService;
//
//@Service
//public class ConfigCacheServiceImpl implements ConfigCacheService {
//    private final Map<String, String> cache = new ConcurrentHashMap<>();
//
//    public ConfigCacheServiceImpl() {
//        // 初始化缓存
//        cache.put("key1", "value1");
//        cache.put("key2", "value2");
//
//        // 定期更新缓存
//        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
//        scheduler.scheduleAtFixedRate(this::updateCache, 5, 5,TimeUnit.SECONDS);
//    }
//
//    @Override
//    public String getConfigValueByKey(String configKey) {
//        return cache.getOrDefault(configKey, "Default Value");
//    }
//
//    @Override
//    public String getValueByKey(String key) {
//        String cacheValue = cache.get(key);
//        if (StringUtils.isNotEmpty(cacheValue)) {
//            return cacheValue;
//        }
//        // 如果缓存中没有，可以在这里添加逻辑从其他地方获取配置值
//        // 例如从默认配置中获取
//        return cache.getOrDefault(key, "Default Value");
//    }
//
//
//    private void updateCache() {
//        // 模拟缓存更新
//        cache.put("key1", "updated_value1_" + System.currentTimeMillis());
//        cache.put("key2", "updated_value2_" + System.currentTimeMillis());
//    }
//}
