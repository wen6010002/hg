package cn.szhg.tduck.treasure.constants.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * QueryLogicEnum 逻辑枚举
 *
 * @author WuChaoRun
 * @createTime 2023/12/25 14:52:32
 */
@Getter
@AllArgsConstructor
public enum QueryLogicEnum {
    /**
     * 等于
     */
    AND("AND"),
    /**
     * 不等于
     */
    OR("OR"),
    /**
     * 异常
     */
    ERROR("ERROR");

    /**
     * 代码*
     */
    private String code;

    /**
     * 根据代码获取查询逻辑枚举
     *
     * @param code 代码
     * @return 逻辑枚举
     */
    @JsonCreator
    public static QueryLogicEnum getLogicEnum(String code) {
        for (QueryLogicEnum logicEnum : QueryLogicEnum.values()) {
            if (logicEnum.getCode().equals(code)) {
                return logicEnum;
            }
        }
        return ERROR;
    }
}
