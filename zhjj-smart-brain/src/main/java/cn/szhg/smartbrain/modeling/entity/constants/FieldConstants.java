package cn.szhg.smartbrain.modeling.entity.constants;

/**
 * 用于 定义统计统计通关查验数据基础条目
 */
public class FieldConstants {
    public static final String VE_LICENSE = "veLicense";
    public static final String DRIVER_NAME = "driverName";
    public static final String AGENT_NAME = "agentName";
    public static final String TRADE_NAME = "tradeName";
    public static final String OWNER_NAME = "ownerName";
    public static final String GOODS_NAMES = "goodsNames";

    // 将这些字段组织为一个数组常量
    public static final String[] FIELDS = {
            VE_LICENSE,
            DRIVER_NAME,
            AGENT_NAME,
            TRADE_NAME,
            OWNER_NAME,
            GOODS_NAMES
    };
}