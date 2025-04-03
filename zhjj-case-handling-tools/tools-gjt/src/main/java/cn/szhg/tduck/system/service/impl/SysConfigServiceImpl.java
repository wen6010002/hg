//package cn.szhg.tduck.system.service.impl;
//
//
//import cn.hutool.core.convert.Convert;
//import cn.hutool.core.util.ObjectUtil;
//import cn.hutool.core.util.StrUtil;
//import cn.szhg.tduck.system.entity.SysConfigEntity;
//import cn.szhg.tduck.system.service.SysConfigService;
//import com.baomidou.mybatisplus.core.conditions.Wrapper;
//import com.baomidou.mybatisplus.core.toolkit.Wrappers;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//
//import jakarta.annotation.PostConstruct;
//import lombok.RequiredArgsConstructor;
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.stereotype.Service;
//
//import java.util.Collection;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//import java.util.function.Function;
//
///**
// * 参数配置 服务层实现
// *
// * @author smalljop
// */
//@Service
//@RequiredArgsConstructor
//public  class SysConfigServiceImpl  implements SysConfigService {
////    private final SysConfigMapper configMapper;
////
////    private final CaffeineUtils caffeineUtils;
////
////    /**
////     * 项目启动时,初始化参数到缓存
////     */
////    @PostConstruct
////    public void init() {
////        loadingConfigCache();
////    }
////
////
////    /**
////     * 根据键名查询参数配置信息
////     *
////     * @param configKey 参数key
////     * @return 参数键值
////     */
////    @Override
////    public String getConfigValueByKey(String configKey) {
////        String configValue = Convert.toStr(caffeineUtils.get(RedisKeyConstants.REDIS_DIRECTORY + getCacheKey(configKey)));
////        if (StringUtils.isNotEmpty(configValue)) {
////            return configValue;
////        }
////        SysConfigEntity config = getConfigByKey(configKey);
////        if (ObjectUtil.isNotNull(config)) {
////            return config.getConfigValue();
////        }
////        return StringUtils.EMPTY;
////    }
////
////
////    /**
////     * 根据键名查询参数配置信息
////     *
////     * @param configKey 参数key
////     * @return 参数键值
////     */
////    @Override
////    public SysConfigEntity getConfigByKey(String configKey) {
////        SysConfigEntity config = new SysConfigEntity();
////        config.setConfigKey(configKey);
////        SysConfigEntity retConfig = configMapper.selectOne(Wrappers.<SysConfigEntity>lambdaQuery().eq(SysConfigEntity::getConfigKey, configKey));
////        if (ObjectUtil.isNotNull(retConfig)) {
////            caffeineUtils.put(RedisKeyConstants.REDIS_DIRECTORY + getCacheKey(configKey), retConfig.getConfigValue());
////            return retConfig;
////        }
////        return retConfig;
////    }
////
////
////    /**
////     * 新增参数配置
////     *
////     * @param config 参数配置信息
////     * @return 结果
////     */
////    @Override
////    public int saveConfig(SysConfigEntity config) {
////        int row = configMapper.insert(config);
////        if (row > 0) {
////            caffeineUtils.put(RedisKeyConstants.REDIS_DIRECTORY + getCacheKey(config.getConfigKey()), config.getConfigValue());
////        }
////        return row;
////    }
////
////    /**
////     * 修改参数配置
////     *
////     * @param config 参数配置信息
////     * @return 结果
////     */
////    @Override
////    public int updateConfig(SysConfigEntity config) {
////        int row = configMapper.updateById(config);
////        if (row > 0) {
////            caffeineUtils.put(RedisKeyConstants.REDIS_DIRECTORY + getCacheKey(config.getConfigKey()), config.getConfigValue());
////        }
////        return row;
////    }
////
////    /**
////     * 批量删除参数信息
////     *
////     * @param configIds 需要删除的参数ID
////     * @return 结果 结果
////     */
////    @Override
////    public void deleteConfigByIds(List<String> configIds) {
////        for (String configId : configIds) {
////            SysConfigEntity config = this.getById(configId);
////            if (StrUtil.equals(UserConstants.YES, config.getConfigType())) {
////                throw new BaseException(String.format("内置参数【%1$s】不能删除 ", config.getConfigKey()));
////            }
////            this.removeByIds(configIds);
////            caffeineUtils.delete(RedisKeyConstants.REDIS_DIRECTORY + getCacheKey(config.getConfigKey()));
////        }
////    }
////
////    /**
////     * 加载参数缓存数据
////     */
////    @Override
////    public void loadingConfigCache() {
////        List<SysConfigEntity> configsList = configMapper.selectList(null);
////        for (SysConfigEntity config : configsList) {
////            caffeineUtils.put(RedisKeyConstants.REDIS_DIRECTORY + getCacheKey(config.getConfigKey()), config.getConfigValue());
////        }
////    }
////
////    /**
////     * 清空参数缓存数据
////     */
////    @Override
////    public void clearConfigCache() {
////        caffeineUtils.removePattern(RedisKeyConstants.REDIS_DIRECTORY + SysRedisKeyConstants.SYS_CONFIG_KEY + "*");
////    }
////
////    /**
////     * 重置参数缓存数据
////     */
////    @Override
////    public void resetConfigCache() {
////        clearConfigCache();
////        loadingConfigCache();
////    }
////
////    /**
////     * 校验参数键名是否唯一
////     *
////     * @param config 参数配置信息
////     * @return 结果
////     */
////    @Override
////    public String checkConfigKeyUnique(SysConfigEntity config) {
////        String configId = ObjectUtil.isNull(config.getId()) ? "-1L" : config.getId();
////        SysConfigEntity info = configMapper.selectOne(Wrappers.<SysConfigEntity>lambdaQuery().eq(SysConfigEntity::getConfigKey, config.getConfigKey()));
////        if (ObjectUtil.isNotNull(info) && ObjectUtil.notEqual(info.getId(), configId)) {
////            return UserConstants.NOT_UNIQUE;
////        }
////        return UserConstants.UNIQUE;
////    }
////
////    /**
////     * 设置cache key
////     *
////     * @param configKey 参数键
////     * @return 缓存键key
////     */
////    private String getCacheKey(String configKey) {
////        return SysRedisKeyConstants.SYS_CONFIG_KEY + configKey;
////    }
//
//
//    @Override
//    public String getConfigValueByKey(String configKey) {
//        return "";
//    }
//
//    @Override
//    public SysConfigEntity getConfigByKey(String configKey) {
//        return null;
//    }
//
//    @Override
//    public int saveConfig(SysConfigEntity config) {
//        return 0;
//    }
//
//    @Override
//    public int updateConfig(SysConfigEntity config) {
//        return 0;
//    }
//
//    @Override
//    public void deleteConfigByIds(List<String> configIds) {
//
//    }
//
//    @Override
//    public void loadingConfigCache() {
//
//    }
//
//    @Override
//    public void clearConfigCache() {
//
//    }
//
//    @Override
//    public void resetConfigCache() {
//
//    }
//
//    @Override
//    public String checkConfigKeyUnique(SysConfigEntity config) {
//        return "";
//    }
//
//    @Override
//    public boolean saveBatch(Collection<SysConfigEntity> entityList, int batchSize) {
//        return false;
//    }
//
//    @Override
//    public boolean saveOrUpdateBatch(Collection<SysConfigEntity> entityList, int batchSize) {
//        return false;
//    }
//
//    @Override
//    public boolean updateBatchById(Collection<SysConfigEntity> entityList, int batchSize) {
//        return false;
//    }
//
//    @Override
//    public boolean saveOrUpdate(SysConfigEntity entity) {
//        return false;
//    }
//
//    @Override
//    public SysConfigEntity getOne(Wrapper<SysConfigEntity> queryWrapper, boolean throwEx) {
//        return null;
//    }
//
//    @Override
//    public Optional<SysConfigEntity> getOneOpt(Wrapper<SysConfigEntity> queryWrapper, boolean throwEx) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Map<String, Object> getMap(Wrapper<SysConfigEntity> queryWrapper) {
//        return Map.of();
//    }
//
//    @Override
//    public <V> V getObj(Wrapper<SysConfigEntity> queryWrapper, Function<? super Object, V> mapper) {
//        return null;
//    }
//}
