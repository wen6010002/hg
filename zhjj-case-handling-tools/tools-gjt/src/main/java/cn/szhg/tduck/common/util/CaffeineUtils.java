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
    /**
     * 若指定键不存在，则将值放入缓存。
     *
     * @param key   缓存键，不能为空
     * @param value 缓存值，可以为null（取决于Caffeine配置）
     * @return true 表示成功插入（原不存在）；false 表示已存在，未插入
     * @throws IllegalArgumentException 如果 key 为 null
     */
    public boolean putIfAbsent(String key, Object value) {
        if (key == null) {
            throw new IllegalArgumentException("缓存 key 不能为空");
        }
        // putIfAbsent 返回的是之前的值：null 表示之前不存在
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
                .toList();

        keysToRemove.forEach(caffeineCache::invalidate);
    }



}
