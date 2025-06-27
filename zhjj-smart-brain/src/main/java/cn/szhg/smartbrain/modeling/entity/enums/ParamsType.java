package cn.szhg.smartbrain.modeling.entity.enums;

public enum ParamsType {

    CHIEF("科长", "人员类型"),
    EXAMINE("审核", "人员类型"),
    CHECK_PERSON("查验人员", "人员类型"),
    ROAD_TRANSPORT("公路运输", "运输方式"),
    WATER_TRANSPORT("水路运输", "运输方式"),

    TAI_YI("太一", "单位类型"),
    MENG_DE("孟德", "单位类型"),
    CAI_YV("才裕", "单位类型"),

    DISCOVERY_ANOMALIES("发现异常", "查验结果"),
    ;


    private final String code;
    private final String info;

    ParamsType(String code, String info)
    {
        this.code = code;
        this.info = info;
    }

    public String getCode()
    {
        return code;
    }

    public String getInfo()
    {
        return info;
    }


    /**
     * 根据代码值获取对应的枚举实例
     * @param code 代码值
     * @return 对应的枚举实例，如果未找到则返回null
     */
    public static ParamsType fromCode(Integer code) {
        for (ParamsType status : ParamsType.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
}