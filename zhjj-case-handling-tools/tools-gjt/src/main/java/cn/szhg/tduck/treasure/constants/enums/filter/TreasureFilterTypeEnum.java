package cn.szhg.tduck.treasure.constants.enums.filter;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * TreasureFilterTypeEnum 过滤类型枚举
 *
 * @author WuChaoRun
 * &#064;createTime  2024/2/28 09:55:06
 */
@Getter
@AllArgsConstructor
public enum TreasureFilterTypeEnum {
    /**
     * 区域规则
     */
    ADDRESS("address", "区域规则"),
    /**
     * 现金规则
     */
    CASH("cash", "现金规则"),
    /**
     * 理财规则
     */
    FINANCE("finance", "理财规则"),
    /**
     * 正当收入规则
     */
    LEGITIMATE_INCOME("legitimate-income", "正当收入规则"),
    /**
     * 大额消费规则
     */
    LARGE_SCALE_CONSUMPTION("large-scale-consumption", "大额消费规则"),
    /**
     * 他人转账规则
     */
    OTHER_TRANSFER("other-transfer", "他人转账规则"),
    /**
     * 共同交易规则
     */
    JOINT_TRANSACTION("joint-transaction", "共同交易规则"),
    /**
     * 流水属性规则
     */
    STATEMENT_ATTRIBUTES("statement-attributes", "流水属性规则"),
    /**
     * 屏蔽规则
     */
    SHIELD("shield", "屏蔽规则");

    /**
     * 代码*
     */
    private final String code;
    /**
     * 标签*
     */
    private final String label;

    /**
     * 根据代码获取查询逻辑枚举
     *
     * @param code 代码
     * @return 逻辑枚举
     */
    @JsonCreator
    public static TreasureFilterTypeEnum getFilterTypeEnumByCode(String code) {
        for (TreasureFilterTypeEnum filterTypeEnum : TreasureFilterTypeEnum.values()) {
            if (filterTypeEnum.getCode().equals(code)) {
                return filterTypeEnum;
            }
        }
        return null;
    }

    /**
     * 根据代码获取查询逻辑枚举
     *
     * @param label 标签
     * @return 逻辑枚举
     */
    @JsonCreator
    public static TreasureFilterTypeEnum getFilterTypeEnumByLabel(String label) {
        for (TreasureFilterTypeEnum filterTypeEnum : TreasureFilterTypeEnum.values()) {
            if (filterTypeEnum.getLabel().equals(label)) {
                return filterTypeEnum;
            }
        }
        return null;
    }

    /**
     * 根据代码获取标签
     *
     * @param code 代码
     * @return 逻辑枚举
     */
    @JsonCreator
    public static String getLabelByCode(String code) {
        for (TreasureFilterTypeEnum filterTypeEnum : TreasureFilterTypeEnum.values()) {
            if (filterTypeEnum.getCode().equals(code)) {
                return filterTypeEnum.getCode();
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
        for (TreasureFilterTypeEnum filterTypeEnum : TreasureFilterTypeEnum.values()) {
            if (filterTypeEnum.getLabel().equals(label)) {
                return filterTypeEnum.getCode();
            }
        }
        return label;
    }
}
