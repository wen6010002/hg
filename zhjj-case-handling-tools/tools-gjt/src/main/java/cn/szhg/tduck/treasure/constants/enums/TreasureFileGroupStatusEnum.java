package cn.szhg.tduck.treasure.constants.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * TreasureFileGroupStatusEnum 过滤规则组状态枚举类
 *
 * @author WuChaoRun
 * @createTime 2024/2/28 09:55:06
 */
@Getter
@AllArgsConstructor
public enum TreasureFileGroupStatusEnum {

   
    /**
     * 未合并
     */
    UN_MERGED("0", "未合并"),

    /**
     * 合并
     */
    MERGED("1", "合并");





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
    public static TreasureFileGroupStatusEnum getFileStatusEnumByCode(String code) {
        for (TreasureFileGroupStatusEnum fileGroupStatusEnum : TreasureFileGroupStatusEnum.values()) {
            if (fileGroupStatusEnum.getCode().equals(code)) {
                return fileGroupStatusEnum;
            }
        }
        return UN_MERGED;
    }

    /**
     * 根据代码获取查询逻辑枚举
     *
     * @param label 标签
     * @return 逻辑枚举
     */
    @JsonCreator
    public static TreasureFileGroupStatusEnum getFileStatusEnumByLabel(String label) {
        for (TreasureFileGroupStatusEnum fileGroupStatusEnum : TreasureFileGroupStatusEnum.values()) {
            if (fileGroupStatusEnum.getLabel().equals(label)) {
                return fileGroupStatusEnum;
            }
        }
        return UN_MERGED;
    }

    /**
     * 根据代码获取标签
     *
     * @param code 代码
     * @return 逻辑枚举
     */
    @JsonCreator
    public static String getLabelByCode(String code) {
        for (TreasureFileGroupStatusEnum fileGroupStatusEnum : TreasureFileGroupStatusEnum.values()) {
            if (fileGroupStatusEnum.getCode().equals(code)) {
                return fileGroupStatusEnum.getCode();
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
        for (TreasureFileGroupStatusEnum fileGroupStatusEnum : TreasureFileGroupStatusEnum.values()) {
            if (fileGroupStatusEnum.getLabel().equals(label)) {
                return fileGroupStatusEnum.getCode();
            }
        }
        return label;
    }
}
