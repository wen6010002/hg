package cn.szhg.tduck.common.util;


import cn.hutool.core.convert.Convert;
import com.github.benmanes.caffeine.cache.Cache;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.stream.Collectors;


@Slf4j
@Component
@RequiredArgsConstructor
public class CaffeineUtils {



    private final Cache<String, Object> caffeineCache;




    public void clear() {
        caffeineCache.invalidateAll();
    }

    public void put(String key, Object value) {
        caffeineCache.put(key, value);
    }
    public boolean putIfAbsent(String key, Object value) {
        return caffeineCache.asMap().putIfAbsent(key, value) == null;
    }

    public Object get(String key) {
        return caffeineCache.getIfPresent(key);
    }



    public <T> T get(String key, Class<T> clz) {
        Object result = null;
        Map<String, Object> operations = caffeineCache.asMap();
        result = operations.get(key);
        if (null != result) {
            return Convert.convert(clz, result);
        }
        return null;
    }

    /*刪除*/
    public void delete(String key) {
        caffeineCache.invalidate(key);
    }

    public void removePattern(String pattern) {
        // 获取所有键
        ConcurrentMap<String, Object> allEntries = caffeineCache.asMap();

        // 根据模式匹配并删除
        List<String> keysToRemove = allEntries.keySet().stream()
                .filter(key -> key.matches(pattern))
                .collect(Collectors.toList());

        keysToRemove.forEach(caffeineCache::invalidate);
    }



}
