package cn.szhg.tduck.common.util;//package com.tduck.cloud.common.util;
//
//import cn.hutool.core.convert.Convert;
//import lombok.Getter;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
//import org.springframework.data.redis.core.*;
//import org.springframework.stereotype.Component;
//
//import java.util.Collection;
//import java.util.List;
//import java.util.Set;
//import java.util.concurrent.TimeUnit;
//
///**
// * @author smalljop
// * @date 23/09/2018
// */
//@Slf4j
//@Component
//@ConditionalOnBean(RedisTemplate.class)
//public class RedisUtils {
//
//    /**
//     * 默认过期时长，单位：秒 一天
//     */
//    public final static long DEFAULT_EXPIRE = 60 * 60 * 24;
//    /**
//     * 不设置过期时长
//     */
//    public final static long NOT_EXPIRE = -1;
//    @Getter
//    private final RedisTemplate<String, Object> redisTemplate;
//
//
//    public RedisUtils(RedisTemplate<String, Object> redisTemplate) {
//        this.redisTemplate = redisTemplate;
//    }
//
//    /**
//     * 写入缓存
//     *
//     * @param key   主键
//     * @param value 值
//     * @return 是否成功
//     */
//    public boolean set(final String key, Object value) {
//        boolean result = false;
//        try {
//            ValueOperations<String, Object> operations = redisTemplate.opsForValue();
//            operations.set(key, value);
//            result = true;
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return result;
//    }
//
//    /**
//     * 写入缓存设置时效时间
//     *
//     * @param key        key
//     * @param value      value
//     * @param expireTime 过期时间 秒
//     * @return 是否成功
//     */
//    public boolean set(final String key, Object value, Long expireTime) {
//        boolean result = false;
//        try {
//            ValueOperations<String, Object> operations = redisTemplate.opsForValue();
//            operations.set(key, value, expireTime, TimeUnit.SECONDS);
//            result = true;
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return result;
//    }
//
//    /**
//     * 写入缓存设置时效时间
//     *
//     * @param key 主键
//     * @param value 值
//     * @return 是否成功
//     */
//    public boolean set(final String key, Object value, Long expireTime, TimeUnit timeUnit) {
//        boolean result = false;
//        try {
//            ValueOperations<String, Object> operations = redisTemplate.opsForValue();
//            operations.set(key, value);
//            redisTemplate.expire(key, expireTime, timeUnit);
//            result = true;
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return result;
//    }
//
//
//    /**
//     * 批量删除key
//     *
//     * @param pattern 通式
//     */
//    public void removePattern(final String pattern) {
//        Set<String> keys = redisTemplate.keys(pattern);
//        if (keys.size() > 0) {
//            redisTemplate.delete(keys);
//        }
//    }
//
//    /**
//     * 删除对应的value
//     *
//     * @param key 主键
//     */
//    public void remove(final String key) {
//        if (exists(key)) {
//            redisTemplate.delete(key);
//        }
//    }
//
//    /**
//     * 判断缓存中是否有对应的value
//     *
//     * @param key 主键
//     * @return 是否有对应
//     */
//    public boolean exists(final String key) {
//        return redisTemplate.hasKey(key);
//    }
//
//    /**
//     * 根据key 获取过期时间
//     *
//     * @param key 键 不能为null
//     * @return 时间(秒) 返回0,代表为永久有效
//     */
//    public long getExpire(String key) {
//        return redisTemplate.getExpire(key, TimeUnit.SECONDS);
//    }
//
//    /**
//     * 递增
//     *
//     * @param key   键
//     * @param delta 要增加几(大于0)
//     * @return incr
//     */
//    public long incr(String key, long delta) {
//        if (delta < 0) {
//            throw new RuntimeException("递增因子必须大于0");
//        }
//        return redisTemplate.opsForValue().increment(key, delta);
//    }
//
//    /**
//     * 递减
//     *
//     * @param key   键
//     * @param delta 要减少几(小于0)
//     * @return decr
//     */
//    public long decr(String key, long delta) {
//        if (delta < 0) {
//            throw new RuntimeException("递减因子必须大于0");
//        }
//        return redisTemplate.opsForValue().increment(key, -delta);
//    }
//
//    /**
//     * 读取缓存
//     *
//     * @param key 主键
//     * @return 缓存
//     */
//    public Object get(final String key) {
//        ValueOperations<String, Object> operations = redisTemplate.opsForValue();
//        return operations.get(key);
//    }
//
//    /**
//     * 读取缓存
//     *
//     * @param key key
//     * @param clz clz
//     * @param <T> T
//     * @return 缓存
//     */
//    public <T> T get(String key, Class<T> clz) {
//        Object result = null;
//        ValueOperations<String, Object> operations = redisTemplate.opsForValue();
//        result = operations.get(key);
//        if (null != result) {
//            return Convert.convert(clz, result);
//        }
//        return null;
//    }
//
//    /**
//     * 哈希 添加
//     *
//     * @param key 主键
//     * @param hashKey 哈希
//     * @param value 值
//     */
//    public void hmSet(String key, Object hashKey, Object value) {
//        HashOperations<String, Object, Object> hash = redisTemplate.opsForHash();
//        hash.put(key, hashKey, value);
//    }
//
//    /**
//     * 哈希获取数据
//     *
//     * @param key 主键
//     * @param hashKey 哈希
//     * @return 数据
//     */
//    public Object hmGet(String key, Object hashKey) {
//        HashOperations<String, Object, Object> hash = redisTemplate.opsForHash();
//        return hash.get(key, hashKey);
//    }
//
//    /**
//     * 哈希 长度
//     *
//     * @param key 主键
//     */
//    public Long hmSize(String key) {
//        HashOperations<String, Object, Object> hash = redisTemplate.opsForHash();
//        return hash.size(key);
//    }
//
//    /**
//     * 列表添加
//     *
//     * @param k 主键
//     * @param v 值·
//     */
//    public void lPush(String k, Object v) {
//        ListOperations<String, Object> list = redisTemplate.opsForList();
//        list.rightPush(k, v);
//    }
//
//    /**
//     * 列表获取
//     *
//     * @param k 主键
//     * @param l 开始位置
//     * @param l1 长度
//     * @return 列表
//     */
//    public List<Object> lRange(String k, long l, long l1) {
//        ListOperations<String, Object> list = redisTemplate.opsForList();
//        return list.range(k, l, l1);
//    }
//
//    /**
//     * 集合添加
//     *
//     * @param key 主键
//     * @param value 值
//     */
//    public void add(String key, Object value) {
//        SetOperations<String, Object> set = redisTemplate.opsForSet();
//        set.add(key, value);
//    }
//
//    /**
//     * 集合获取
//     *
//     * @param key 主键
//     * @return set
//     */
//    public Set<Object> setMembers(String key) {
//        SetOperations<String, Object> set = redisTemplate.opsForSet();
//        return set.members(key);
//    }
//
//    /**
//     * 集合删除
//     *
//     * @param key 主键
//     * @return 删除结果
//     */
//    public Long setRemove(String key, String value) {
//        SetOperations<String, Object> set = redisTemplate.opsForSet();
//        return set.remove(key, value);
//    }
//
//    /**
//     * 有序集合添加
//     *
//     * @param key 主键
//     * @param value 值
//     * @param score  score
//     */
//    public void zAdd(String key, Object value, double score) {
//        ZSetOperations<String, Object> zset = redisTemplate.opsForZSet();
//        zset.add(key, value, score);
//    }
//
//
//    /**
//     * 有序集合获取
//     *
//     * @param key 主键
//     * @param min 最小
//     * @param max 最大
//     * @return 有序集合
//     */
//    public Set<Object> rangeByScore(String key, double min, double max) {
//        ZSetOperations<String, Object> zset = redisTemplate.opsForZSet();
//        return zset.rangeByScore(key, min, max);
//    }
//
//    public Collection<String> keys(final String pattern) {
//        return redisTemplate.keys(pattern);
//    }
//}
//
//
//
//
