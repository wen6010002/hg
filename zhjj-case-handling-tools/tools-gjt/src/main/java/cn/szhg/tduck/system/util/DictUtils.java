//package cn.szhg.tduck.system.util;
//
//import cn.hutool.core.collection.CollUtil;
//import cn.hutool.core.convert.Convert;
//import cn.hutool.core.util.ObjectUtil;
//import cn.hutool.core.util.StrUtil;
//
//import cn.szhg.tduck.common.constant.CacheConstants;
//import cn.szhg.tduck.common.util.CaffeineUtils;
//import cn.szhg.tduck.common.util.SpringContextUtils;
//import cn.szhg.tduck.system.constant.SysRedisKeyConstants;
//import cn.szhg.tduck.system.entity.SysDictDataEntity;
//import org.apache.commons.lang3.StringUtils;
//
//import java.util.List;
//
///**
// * 字典工具类
// *
// * @author smalljop
// */
//public class DictUtils {
//
//    /**
//     * 设置字典缓存
//     *
//     * @param key          参数键
//     * @param dictDataList 字典数据列表
//     */
//    public static void setDictCache(String key, List<SysDictDataEntity> dictDataList) {
//        SpringContextUtils.getBean(CaffeineUtils.class).put(CacheConstants.REDIS_DIRECTORY + getCacheKey(key), dictDataList);
//    }
//
//    /**
//     * 获取字典缓存
//     *
//     * @param key 参数键
//     * @return dictDataList 字典数据列表
//     */
//    public static List<SysDictDataEntity> getDictCache(String key) {
//        Object cacheObj = SpringContextUtils.getBean(CaffeineUtils.class).get(CacheConstants.REDIS_DIRECTORY + getCacheKey(key));
//        if (ObjectUtil.isNotNull(cacheObj)) {
//            return Convert.toList(SysDictDataEntity.class, cacheObj);
//        }
//        return null;
//    }
//
//    /**
//     * 根据字典类型和字典值获取字典标签
//     *
//     * @param dictType  字典类型
//     * @param dictValue 字典值
//     * @return 字典标签
//     */
//    public static String getDictLabel(String dictType, String dictValue) {
//        return getDictLabel(dictType, dictValue, StrUtil.COMMA);
//    }
//
//    /**
//     * 根据字典类型和字典标签获取字典值
//     *
//     * @param dictType  字典类型
//     * @param dictLabel 字典标签
//     * @return 字典值
//     */
//    public static String getDictValue(String dictType, String dictLabel) {
//        return getDictValue(dictType, dictLabel, StrUtil.COMMA);
//    }
//
//    /**
//     * 根据字典类型和字典值获取字典标签
//     *
//     * @param dictType  字典类型
//     * @param dictValue 字典值
//     * @param separator 分隔符
//     * @return 字典标签
//     */
//    public static String getDictLabel(String dictType, String dictValue, String separator) {
//        StringBuilder propertyString = new StringBuilder();
//        List<SysDictDataEntity> dataList = getDictCache(dictType);
//        if (ObjectUtil.isNull(dataList)) {
//            return null;
//        }
//        if (StrUtil.containsAny(dictValue, separator) && CollUtil.isNotEmpty(dataList)) {
//            for (SysDictDataEntity dict : dataList) {
//                for (String value : dictValue.split(separator)) {
//                    if (value.equals(dict.getDictValue())) {
//                        propertyString.append(dict.getDictLabel()).append(separator);
//                        break;
//                    }
//                }
//            }
//        } else {
//            for (SysDictDataEntity dict : dataList) {
//                if (dictValue.equals(dict.getDictValue())) {
//                    return dict.getDictLabel();
//                }
//            }
//        }
//        return StringUtils.stripEnd(propertyString.toString(), separator);
//    }
//
//    /**
//     * 根据字典类型和字典标签获取字典值
//     *
//     * @param dictType  字典类型
//     * @param dictLabel 字典标签
//     * @param separator 分隔符
//     * @return 字典值
//     */
//    public static String getDictValue(String dictType, String dictLabel, String separator) {
//        StringBuilder propertyString = new StringBuilder();
//        List<SysDictDataEntity> dataList = getDictCache(dictType);
//        if (ObjectUtil.isNull(dataList)) {
//            return null;
//        }
//        if (StringUtils.containsAny(separator, dictLabel) && CollUtil.isNotEmpty(dataList)) {
//            for (SysDictDataEntity dict : dataList) {
//                for (String label : dictLabel.split(separator)) {
//                    if (label.equals(dict.getDictLabel())) {
//                        propertyString.append(dict.getDictValue()).append(separator);
//                        break;
//                    }
//                }
//            }
//        } else {
//            for (SysDictDataEntity dict : dataList) {
//                if (dictLabel.equals(dict.getDictLabel())) {
//                    return dict.getDictValue();
//                }
//            }
//        }
//        return StringUtils.stripEnd(propertyString.toString(), separator);
//    }
//
//    /**
//     * 删除指定字典缓存
//     *
//     * @param key 字典键
//     */
//    public static void removeDictCache(String key) {
//        SpringContextUtils.getBean(CaffeineUtils.class).delete(CacheConstants.REDIS_DIRECTORY + getCacheKey(key));
//    }
//
//    /**
//     * 清空字典缓存
//     */
//    public static void clearDictCache() {
//        SpringContextUtils.getBean(CaffeineUtils.class).removePattern(CacheConstants.REDIS_DIRECTORY + SysRedisKeyConstants.SYS_DICT_KEY + "*");
//    }
//
//    /**
//     * 设置cache key
//     *
//     * @param configKey 参数键
//     * @return 缓存键key
//     */
//    public static String getCacheKey(String configKey) {
//        return CacheConstants.REDIS_DIRECTORY + SysRedisKeyConstants.SYS_DICT_KEY + configKey;
//    }
//
//}
