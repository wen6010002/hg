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
    LEADING_ENTERPRISES("先行企业", "实体类型"),
    HANDLING_ENTERPRISE("经办企业", "实体类型"),
    INSPECT_ENTERPRISES("稽查企业", "实体类型"),
    BID_WINNING_ENTERPRISE("中标企业", "实体类型"),
    CUSTOMS_DECLARATION_NUMBER("报关单号", "实体类型"),
    DELIVERY_NUMBERS("提运单号", "实体类型"),
    INSPECTION_RECORD("查验任务单号", "实体类型"),
    TIME_DESCRIPTION("时效描述", "实体类型"),
    PASSENGER_GANG("旅客团伙", "实体类型"),
    VIRTUAL("虚拟", "实体类型"),
    MAIL("邮件", "实体类型"),
    EXIT("E", "出境"),
    ;
    private final String code;
    private final String info;

    ParamsType(String code, String info)
    {
        this.code = code;
        this.info = info;
    }

}