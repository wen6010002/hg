package cn.szhg.smartbrain.home.untils;

import java.util.HashMap;
import java.util.Map;

public class EntityTypeMapperUtils {
    // 定义一个私有的静态映射表
    private static final Map<String, String> ENTITY_TYPE_MAPPING = new HashMap<>();

    // 静态代码块，用于初始化映射表
    static {
        ENTITY_TYPE_MAPPING.put("申报单位", "AGENT_CODE");
        ENTITY_TYPE_MAPPING.put("经营单位", "TRADE_CO");
        ENTITY_TYPE_MAPPING.put("车牌", "VE_LICENSE_NO_FULL");
    }

    /**
     * 根据输入的实体类型获取对应的映射值
     *
     * @param entityType 输入的实体类型
     * @return 映射值，如果不存在则返回null
     */
    public static String getMappingValue(String entityType) {
        return ENTITY_TYPE_MAPPING.get(entityType);
    }
}
