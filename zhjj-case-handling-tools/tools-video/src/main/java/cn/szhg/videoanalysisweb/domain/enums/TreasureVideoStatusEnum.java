package cn.szhg.videoanalysisweb.domain.enums;

import cn.hutool.core.util.ObjectUtil;
import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * TreasureVideoStatusEnum 文件状态枚举
 *
 * @author WuChaoRun
 * @createTime 2024/2/28 09:55:06
 */
@Getter
@AllArgsConstructor
public enum TreasureVideoStatusEnum {
    /**
     * 刚上传,未处理 0
     */
    VIDEO_UPLOADED(0, "刚上传,未处理"),
    /**
     * 已提取 1
     */
    VIDEO_HANDLING(1, "推理中"),
    /**
     * 处理结果完成 2
     */
    VIDEO_RESULT_SUCCESS(2, "完成"),
    /**
     * 处理结果异常 3
     */
    VIDEO_RESULT_FAILED(3, "异常"),
    /**
     * 中断，已重复 4
     */
    VIDEO_INTERRUPTED(4, "中断，已重复");

    /**
     * 代码*
     */
    private final Integer code;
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
    public static TreasureVideoStatusEnum getVideoStatusEnumByCode(Integer code) {
        for (TreasureVideoStatusEnum itemEnum : TreasureVideoStatusEnum.values()) {
            if (ObjectUtil.equals(itemEnum.getCode(), code)) {
                return itemEnum;
            }
        }
        return VIDEO_UPLOADED;
    }

    /**
     * 根据代码获取查询逻辑枚举
     *
     * @param label 标签
     * @return 逻辑枚举
     */
    @JsonCreator
    public static TreasureVideoStatusEnum getVideoStatusEnumByLabel(String label) {
        for (TreasureVideoStatusEnum itemEnum : TreasureVideoStatusEnum.values()) {
            if (itemEnum.getLabel().equals(label)) {
                return itemEnum;
            }
        }
        return VIDEO_UPLOADED;
    }

    /**
     * 根据代码获取标签
     *
     * @param code 代码
     * @return 逻辑枚举
     */
    @JsonCreator
    public static String getLabelByCode(Integer code) {
        for (TreasureVideoStatusEnum itemEnum : TreasureVideoStatusEnum.values()) {
            if (ObjectUtil.equals(itemEnum.getCode(), code)) {
                return itemEnum.getLabel();
            }
        }
        return null;
    }

    /**
     * 根据代码获取标签
     *
     * @param label 标签
     * @return 逻辑枚举
     */
    @JsonCreator
    public static Integer getCodeByLabel(String label) {
        for (TreasureVideoStatusEnum itemEnum : TreasureVideoStatusEnum.values()) {
            if (itemEnum.getLabel().equals(label)) {
                return itemEnum.getCode();
            }
        }
        return null;
    }
}
