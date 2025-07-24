package cn.szhg.smartbrain.modeling.entity.constants;


import java.util.HashMap;
import java.util.Map;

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



    //关区-派驻组 映射
    private static final Map<String, String> OPERATE_MAPPING = new HashMap<>();

    static {
        OPERATE_MAPPING.put("5301", "党委第一派驻纪检组");
        OPERATE_MAPPING.put("5317", "党委第二派驻纪检组");
        OPERATE_MAPPING.put("5345", "党委第三派驻纪检组");
        OPERATE_MAPPING.put("5302", "党委第四派驻纪检组");
        OPERATE_MAPPING.put("5320", "党委第五派驻纪检组");
        OPERATE_MAPPING.put("5303", "党委第六派驻纪检组");
        OPERATE_MAPPING.put("5304", "党委第七派驻纪检组");
        OPERATE_MAPPING.put("5316", "党委第八派驻纪检组");
        OPERATE_MAPPING.put("5354", "党委第九派驻纪检组");
        OPERATE_MAPPING.put("5348", "党委第十派驻纪检组");
        OPERATE_MAPPING.put("5331", "党委第十一派驻纪检组");
        OPERATE_MAPPING.put("5353", "党委第十二派驻纪检组");
        OPERATE_MAPPING.put("5314", "党委第十三派驻纪检组");
        OPERATE_MAPPING.put("5318", "党委第十四派驻纪检组");
        OPERATE_MAPPING.put("5305", "党委第十五派驻纪检组");
        OPERATE_MAPPING.put("5340", "党委第十六派驻纪检组");
        OPERATE_MAPPING.put("5307", "党委第十七派驻纪检组");
        OPERATE_MAPPING.put("5355", "党委第十八派驻纪检组");
        OPERATE_MAPPING.put("5356", "党委第十九派驻纪检组");
        OPERATE_MAPPING.put("5319", "党委第二十派驻纪检组");
        OPERATE_MAPPING.put("5309", "党委第二十一派驻纪检组");
        OPERATE_MAPPING.put("5306", "党委第二十二派驻纪检组");
        OPERATE_MAPPING.put("5321", "党委第二十三派驻纪检组");
        OPERATE_MAPPING.put("5352", "党委第二十四派驻纪检组");
        OPERATE_MAPPING.put("5357", "党委第二十五派驻纪检组");
        OPERATE_MAPPING.put("5358", "党委第二十六派驻纪检组");
        OPERATE_MAPPING.put("5308", "党委第二十七派驻纪检组");
        OPERATE_MAPPING.put("5339", "党委第二十八派驻纪检组");
        OPERATE_MAPPING.put("5341", "党委第二十九派驻纪检组");
        OPERATE_MAPPING.put("5338", "党委第三十派驻纪检组");
        OPERATE_MAPPING.put("5315", "党委第三十一派驻纪检组");
    }

    /**
     * 根据 code 获取对应的值
     * @param code 键
     * @return 值（如果不存在返回 null 或者你可以自定义默认值）
     */
    public static String getOperateMapping(String code) {
        return OPERATE_MAPPING.get(code);
    }


}