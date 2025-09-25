package cn.szhg.profile.infrastructure.cache;

import cn.hutool.core.collection.CollUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Supplier;

/**
 * 缓存模板类
 * 提供通用的双重检查锁定缓存逻辑，避免代码重复
 *
 * @author jinwuang
 */
@Component
@RequiredArgsConstructor
public class CacheTemplate {

    private final RedisTemplate<String, Object> redisTemplate;

    private static final ReentrantLock LOCK = new ReentrantLock();

    /**
     * 获取缓存数据，如果缓存不存在则执行数据加载器获取数据并缓存
     *
     * @param cacheKey 缓存键
     * @param dataLoader 数据加载器
     * @param <T> 数据类型
     * @return 缓存的数据
     */
    public <T> List<T> getOrLoad(String cacheKey, Supplier<List<T>> dataLoader) {
        List<T> cachedData = (List<T>) redisTemplate.opsForValue().get(cacheKey);

        // 缓存命中，直接返回
        if (CollUtil.isNotEmpty(cachedData)) {
            return cachedData;
        }

        // 缓存未命中，加锁重建缓存
        LOCK.lock();
        try {
            // 双重检查：再次确认缓存是否已重建
            cachedData = (List<T>) redisTemplate.opsForValue().get(cacheKey);
            if (CollUtil.isNotEmpty(cachedData)) {
                return cachedData;
            }

            // 从数据源加载数据
            List<T> freshData = dataLoader.get();

            // 写入缓存
            redisTemplate.opsForValue().set(cacheKey, freshData);

            return freshData;
        } finally {
            LOCK.unlock();
        }
    }
}