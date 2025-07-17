package cn.szhg.smartbrain.modeling.entity.enums;

import lombok.Getter;

@Getter
public enum ParamsType {

    CHIEF("科长", "人员类型"),
    EXAMINE("审核", "人员类型"),
    CHECK_PERSON("查验人员", "人员类型"),
    ROAD_TRANSPORT("公路运输", "运输方式"),
    WATER_TRANSPORT("水路运输", "运输方式"),
    DISCOVERY_ANOMALIES("发现异常", "查验结果"),
    ;
    private final String code;
    private final String info;

    ParamsType(String code, String info)
    {
        this.code = code;
        this.info = info;
    }

}