package cn.szhg.tduck.treasure.constants.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 条件类型枚举 QueryConditionType
 *
 * @author WuChaoRun
 * @createTime 2023/12/10 17:54:28
 */
@Getter
@AllArgsConstructor
public enum QueryConditionTypeEnum {
    /**
     * 条件
     */
    CONDITION("condition"),
    /**
     * 分组
     */
    GROUP("group"),
    /**
     * 异常
     */
    ERROR("ERROR");

    /**
     * 标签*
     */
    private String label;

    /**
     * 根据代码获取条件类型枚举*
     *
     * @param label 代码
     * @return 条件类型枚举
     */
    @JsonCreator
    public static QueryConditionTypeEnum getConditionTypeEnumByLabel(String label) {
        for (QueryConditionTypeEnum conditionTypeEnum : QueryConditionTypeEnum.values()) {
            if (conditionTypeEnum.getLabel().equals(label)) {
                return conditionTypeEnum;
            }
        }
        return ERROR;
    }
}
