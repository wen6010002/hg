package cn.szhg.tduck.treasure.constants.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * TreasureFileStatusEnum 文件状态枚举
 *
 * @author WuChaoRun
 * @createTime 2024/2/28 09:55:06
 */
@Getter
@AllArgsConstructor
public enum TreasureAccountEnum {
    /**
     * 正常
     */
    ACCOUNT_NORMAL("0", "正常"),
    /**
     * 卡号重复
      */
    ACCOUNT_DUPLICATE("1", "卡号重复"),


    /**
     * 账号重复
     */
    ACCOUNT_REPEAT("2", "账号重复"),
    /**
     * 账号卡号重复
     */
    ACCOUNT_REPEAT_ACCOUNT("3", "账号卡号重复");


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
    public static TreasureAccountEnum getAccountNormal(String code) {
        for (TreasureAccountEnum accountEnum : TreasureAccountEnum.values()) {
            if (accountEnum.getCode().equals(code)) {
                return accountEnum;
            }
        }
        return ACCOUNT_NORMAL;
    }

    /**
     * 根据代码获取查询逻辑枚举
     *
     * @param label 标签
     * @return 逻辑枚举
     */
    @JsonCreator
    public static TreasureAccountEnum getAccountStatusEnumByLabel(String label) {
        for (TreasureAccountEnum accountEnum : TreasureAccountEnum.values()) {
            if (accountEnum.getLabel().equals(label)) {
                return accountEnum;
            }
        }
        return ACCOUNT_NORMAL;
    }

    /**
     * 根据代码获取标签
     *
     * @param code 代码
     * @return 逻辑枚举
     */
    @JsonCreator
    public static String getLabelByCode(String code) {
        for (TreasureAccountEnum fileStatusEnum : TreasureAccountEnum.values()) {
            if (fileStatusEnum.getCode().equals(code)) {
                return fileStatusEnum.getCode();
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
        for (TreasureAccountEnum fileStatusEnum : TreasureAccountEnum.values()) {
            if (fileStatusEnum.getLabel().equals(label)) {
                return fileStatusEnum.getCode();
            }
        }
        return label;
    }
}
