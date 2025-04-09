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
public enum TreasureFileStatusEnum {
//    /**
//     * 刚上传,未处理 0
//     */
//    FILE_UPLOADED("0", "刚上传,未处理"),
    /**
     * 提取中 1
      */
    FILE_EXTRACTION_ING("1", "提取中"),

    /**
     * 已提取 2
     */
    FILE_EXTRACTION_SUCCESS("2", "已提取"),
    /**
     * 提取异常 3
     */
    FILE_EXTRACTION_FAILED("3", "提取异常"),

    /**
     * 数据重复 4
     */
    FILE_DUPLICATE("4", "数据重复"),

    /**
     * 文件内容为空 6
     */
    FILE_CONTENT_EMPTY("6", "文件内容为空");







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
    public static TreasureFileStatusEnum getFileStatusEnumByCode(String code) {
        for (TreasureFileStatusEnum fileStatusEnum : TreasureFileStatusEnum.values()) {
            if (fileStatusEnum.getCode().equals(code)) {
                return fileStatusEnum;
            }
        }
        return FILE_EXTRACTION_ING;
    }

    /**
     * 根据代码获取查询逻辑枚举
     *
     * @param label 标签
     * @return 逻辑枚举
     */
    @JsonCreator
    public static TreasureFileStatusEnum getFileStatusEnumByLabel(String label) {
        for (TreasureFileStatusEnum fileStatusEnum : TreasureFileStatusEnum.values()) {
            if (fileStatusEnum.getLabel().equals(label)) {
                return fileStatusEnum;
            }
        }
        return FILE_EXTRACTION_ING;
    }

    /**
     * 根据代码获取标签
     *
     * @param code 代码
     * @return 逻辑枚举
     */
    @JsonCreator
    public static String getLabelByCode(String code) {
        for (TreasureFileStatusEnum fileStatusEnum : TreasureFileStatusEnum.values()) {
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
        for (TreasureFileStatusEnum fileStatusEnum : TreasureFileStatusEnum.values()) {
            if (fileStatusEnum.getLabel().equals(label)) {
                return fileStatusEnum.getCode();
            }
        }
        return label;
    }
}
