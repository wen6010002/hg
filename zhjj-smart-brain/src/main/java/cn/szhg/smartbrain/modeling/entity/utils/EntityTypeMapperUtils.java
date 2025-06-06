package cn.szhg.smartbrain.modeling.entity.utils;
import java.util.HashMap;
import java.util.Map;

public class EntityTypeMapperUtils {
    private static final Map<String, String> ENTITY_TYPE_MAPPING = new HashMap<>();

    static {
        ENTITY_TYPE_MAPPING.put("申报单位", "AGENT_NAME");
        ENTITY_TYPE_MAPPING.put("经营单位", "TRADE_NAME");
        ENTITY_TYPE_MAPPING.put("车牌", "VE_LICENSE_NO_FULL");
        ENTITY_TYPE_MAPPING.put("经营虚拟实体", "TRADE_VT_CODE");
        ENTITY_TYPE_MAPPING.put("申报虚拟实体", "AGENT_VT_CODE");
        ENTITY_TYPE_MAPPING.put("物流企业编号", "LOGISTICS_CODE");
        ENTITY_TYPE_MAPPING.put("电商企业编码", "EBC_CODE");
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
