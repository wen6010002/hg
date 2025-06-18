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
public enum TreasureFileStatus1Enum {
    /**
      * 不能代表正常，status为4时为异表数据重复
     */
    NORMAl("0", "正常"),

    /**
     * 必定数据重复
     */
    FILE_DUPLICATE("1", "源文件数据重复");
    // 当 状态为1时，status 为 2（同表重复），4（同表+异表重复）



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
    public static TreasureFileStatus1Enum getFileStatusEnumByCode(String code) {
        for (TreasureFileStatus1Enum fileStatusEnum : TreasureFileStatus1Enum.values()) {
            if (fileStatusEnum.getCode().equals(code)) {
                return fileStatusEnum;
            }
        }
        return  NORMAl;
    }

    /**
     * 根据代码获取查询逻辑枚举
     *
     * @param label 标签
     * @return 逻辑枚举
     */
    @JsonCreator
    public static TreasureFileStatus1Enum getFileStatusEnumByLabel(String label) {
        for (TreasureFileStatus1Enum fileStatusEnum : TreasureFileStatus1Enum.values()) {
            if (fileStatusEnum.getLabel().equals(label)) {
                return fileStatusEnum;
            }
        }
        return NORMAl;
    }

    /**
     * 根据代码获取标签
     *
     * @param code 代码
     * @return 逻辑枚举
     */
    @JsonCreator
    public static String getLabelByCode(String code) {
        for (TreasureFileStatus1Enum fileStatusEnum : TreasureFileStatus1Enum.values()) {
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
        for (TreasureFileStatus1Enum fileStatusEnum : TreasureFileStatus1Enum.values()) {
            if (fileStatusEnum.getLabel().equals(label)) {
                return fileStatusEnum.getCode();
            }
        }
        return label;
    }
}
