package cn.szhg.tduck.treasure.constants.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * QueryMethodEnum 查询运算符枚举
 *
 * @author WuChaoRun
 * @createTime 2023/12/4 16:03:57
 */
@Getter
@AllArgsConstructor
public enum QueryMethodEnum {
    /**
     * 完全等于
     */
    FULL_EQ("FULL_EQ"),
    /**
     * 完全不等于
     */
    FULL_NE("FULL_NE"),
    /**
     * 等于
     */
    EQ("EQ"),
    /**
     * 不等于
     */
    NE("NE"),
    /**
     * 大于
     */
    GT("GT"),
    /**
     * 大于等于
     */
    GE("GE"),
    /**
     * 小于
     */
    LT("LT"),
    /**
     * 小于等于
     */
    LE("LE"),
    /**
     * 包含,精准匹配
     */
    INCLUDE("INCLUDE"),
    /**
     * 不包含，精准不匹配
     */
    NOT_INCLUDE("NOT_INCLUDE"),
    /**
     * 模糊匹配
     */
    LIKE_MATE("LM"),
    /**
     * 模糊不匹配
     */
    LIKE_NOTE_MATE("LNM"),
    /**
     * 为空
     */
    IS_NULL("IS_NULL"),
    /**
     * 不为空
     */
    NOT_NULL("NOT_NULL"),

    /**
     * 范围
     */
    RANGE("RANGE"),
    /**
     * 时间范围
     */
    TIME_RANGE("TIME_RANGE"),
    /**
     * 异常
     */
    ERROR("ERROR");

    /**
     * 代码*
     */
    private String code;

    /**
     * 根据代码获取查询运算符枚举*
     *
     * @param code 代码
     * @return 查询运算符枚举
     */
    @JsonCreator
    public static QueryMethodEnum getMethodByCode(String code) {
        for (QueryMethodEnum methodEnum : QueryMethodEnum.values()) {
            if (methodEnum.getCode().equals(code)) {
                return methodEnum;
            }
        }
        return ERROR;
    }
}
