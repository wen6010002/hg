package cn.szhg.profile.politicalPortrait.domain.enums.politicalportrait;

import lombok.Getter;

/**
 * 线索状态枚举
 */
@Getter
public enum StatusEnum {
    PROCESSED("0", "已处理"),
    UNPROCESSED("1", "未处理"),
    CLOSED("2", "了结"),
    TRANSFERRED_FOR_VERIFICATION("3", "转核实"),
    KEY_FOCUS("4", "重点关注"),
    TEMPORARILY_SAVED("5", "暂存");

    private final String code;
    private final String description;

    StatusEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    @Override
    public String toString() {
        return "StatusEnum{" +
                "code=" + code +
                ", description='" + description + '\'' +
                '}';
    }
}