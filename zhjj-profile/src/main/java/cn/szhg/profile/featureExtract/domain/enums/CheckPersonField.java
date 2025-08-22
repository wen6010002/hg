package cn.szhg.profile.featureExtract.domain.enums;

import lombok.Getter;

@Getter
public enum CheckPersonField {

    FIRST_REVIEW("初审", "CHECK_PERSON1_CODE"),
    SECOND_REVIEW("复审", "CHECK_PERSON2_CODE"),
    CHIEF_APPROVAL("科长审批", "CHECK_CHIEF_CODE");

    // getter
    private final String label;   // 中文标签
    private final String column;  // 数据库字段名

    CheckPersonField(String label, String column) {
        this.label = label;
        this.column = column;
    }

    /**
     * 根据传入的中文名称，获取对应的数据库字段名
     */
    public static String getColumnByChinese(String chineseLabel) {
        for (CheckPersonField field : values()) {
            if (field.label.equals(chineseLabel)) {
                return field.column;
            }
        }
        return "";
    }
}