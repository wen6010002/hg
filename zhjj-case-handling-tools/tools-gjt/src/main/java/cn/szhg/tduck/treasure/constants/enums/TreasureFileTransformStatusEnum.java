package cn.szhg.tduck.treasure.constants.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * TreasureFileStatusEnum 文件转换状态枚举
 *
 * @author WuChaoRun
 * @createTime 2024/2/28 09:55:06
 */
@Getter
@AllArgsConstructor
public enum TreasureFileTransformStatusEnum {
    /**
     * 刚上传,未转换 0
     */
    FILE_TRANSITION_NO("0", "刚上传,未处理"),
    /**
     * 已转换 1
     */
    FILE_TRANSITION_SUCCESS("1", "已转换"),
    /**
     * 转换异常 2
     */
    FILE_TRANSITION_FAILED("2", "转换异常");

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
    public static TreasureFileTransformStatusEnum getFileStatusEnumByCode(String code) {
        for (TreasureFileTransformStatusEnum fileStatusEnum : TreasureFileTransformStatusEnum.values()) {
            if (fileStatusEnum.getCode().equals(code)) {
                return fileStatusEnum;
            }
        }
        return FILE_TRANSITION_NO;
    }

    /**
     * 根据代码获取查询逻辑枚举
     *
     * @param label 标签
     * @return 逻辑枚举
     */
    @JsonCreator
    public static TreasureFileTransformStatusEnum getFileStatusEnumByLabel(String label) {
        for (TreasureFileTransformStatusEnum fileStatusEnum : TreasureFileTransformStatusEnum.values()) {
            if (fileStatusEnum.getLabel().equals(label)) {
                return fileStatusEnum;
            }
        }
        return FILE_TRANSITION_NO;
    }

    /**
     * 根据代码获取标签
     *
     * @param code 代码
     * @return 逻辑枚举
     */
    @JsonCreator
    public static String getLabelByCode(String code) {
        for (TreasureFileTransformStatusEnum fileStatusEnum : TreasureFileTransformStatusEnum.values()) {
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
        for (TreasureFileTransformStatusEnum fileStatusEnum : TreasureFileTransformStatusEnum.values()) {
            if (fileStatusEnum.getLabel().equals(label)) {
                return fileStatusEnum.getCode();
            }
        }
        return label;
    }
}
