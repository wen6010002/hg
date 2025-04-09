package cn.szhg.tduck.treasure.constants.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * TreasureObjectTypeEnum 对象类型枚举
 *
 * @author WuChaoRun
 * @createTime 2024/2/28 09:55:06
 */
@Getter
@AllArgsConstructor
public enum TreasureObjectTypeEnum {
    /**
     * 人员对象 1
     */
    PERSONNEL("1", "人员对象"),
    /**
     * 机构对象 2
     */
    ORGANIZATION("2", "机构对象");

    /**
     * 代码*
     */
    private String code;
    /**
     * 标签*
     */
    private String label;

    /**
     * 根据代码获取查询逻辑枚举
     *
     * @param code 代码
     * @return 逻辑枚举
     */
    @JsonCreator
    public static TreasureObjectTypeEnum getObjectTypeEnumByCode(String code) {
        for (TreasureObjectTypeEnum objectTypeEnum : TreasureObjectTypeEnum.values()) {
            if (objectTypeEnum.getCode().equals(code)) {
                return objectTypeEnum;
            }
        }
        return PERSONNEL;
    }

    /**
     * 根据代码获取查询逻辑枚举
     *
     * @param label 标签
     * @return 逻辑枚举
     */
    @JsonCreator
    public static TreasureObjectTypeEnum getObjectTypeEnumByLabel(String label) {
        for (TreasureObjectTypeEnum objectTypeEnum : TreasureObjectTypeEnum.values()) {
            if (objectTypeEnum.getLabel().equals(label)) {
                return objectTypeEnum;
            }
        }
        return PERSONNEL;
    }

    /**
     * 根据代码获取标签
     *
     * @param code 代码
     * @return 逻辑枚举
     */
    @JsonCreator
    public static String getLabelByCode(String code) {
        for (TreasureObjectTypeEnum objectTypeEnum : TreasureObjectTypeEnum.values()) {
            if (objectTypeEnum.getCode().equals(code)) {
                return objectTypeEnum.getCode();
            }
        }
        return code;
    }

    /**
     * 根据代码获取标签
     *
     * @param label 标签
     * @return 逻辑枚举
     */
    @JsonCreator
    public static String getCodeByLabel(String label) {
        for (TreasureObjectTypeEnum objectTypeEnum : TreasureObjectTypeEnum.values()) {
            if (objectTypeEnum.getLabel().equals(label)) {
                return objectTypeEnum.getCode();
            }
        }
        return label;
    }
}
