package cn.szhg.tduck.treasure.constants.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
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
    /**
     * 提取中 1
     */
    FILE_EXTRACTION_ING(1, "提取中"),

    /**
     * 已提取 2
     */
    FILE_EXTRACTION_SUCCESS(2, "已提取"),

    /**
     * 提取异常 3
     */
    FILE_EXTRACTION_FAILED(3, "提取异常"),

    /**
     * 数据重复 4
     */
    FILE_DUPLICATE(4, "数据重复"),

    /**
     * 文件内容为空 6
     */
    FILE_CONTENT_EMPTY(6, "文件内容为空");

    private final Integer code;
    private final String label;

    /**
     * 根据 code 获取枚举实例（Jackson 反序列化使用）
     */
    @JsonCreator
    public static TreasureFileStatusEnum fromCode(Integer code) {
        for (TreasureFileStatusEnum value : values()) {
            if (value.getCode().equals(code)) {
                return value;
            }
        }
        return FILE_EXTRACTION_ING; // 或抛出异常
    }

    /**
     * 根据 code 获取 label
     */
    public static String getLabelByCode(Integer code) {
        for (TreasureFileStatusEnum value : values()) {
            if (value.getCode().equals(code)) {
                return value.getLabel();
            }
        }
        return null;
    }

    /**
     * 根据 label 获取枚举实例
     */
    public static TreasureFileStatusEnum fromLabel(String label) {
        for (TreasureFileStatusEnum value : values()) {
            if (value.getLabel().equals(label)) {
                return value;
            }
        }
        return FILE_EXTRACTION_ING; // 或抛出异常
    }

    /**
     * 根据 label 获取 code
     */
    public static Integer getCodeByLabel(String label) {
        for (TreasureFileStatusEnum value : values()) {
            if (value.getLabel().equals(label)) {
                return value.getCode();
            }
        }
        return null;
    }

    /**
     * Jackson 序列化时使用 code 输出
     */
    @JsonValue
    public Integer jsonValue() {
        return code;
    }
}
