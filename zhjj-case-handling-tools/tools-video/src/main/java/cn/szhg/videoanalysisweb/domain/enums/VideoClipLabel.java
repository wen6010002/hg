package cn.szhg.videoanalysisweb.domain.enums;

import cn.hutool.core.util.ObjectUtil;
import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum VideoClipLabel {
    /**
     * 大陆车牌 0
     */
    MAINLAND("0", "大陆车牌"),
    /**
     * 香港车牌 1
     */
    HONGKONG("1", "香港车牌");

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
    public static VideoClipLabel getVideoStatusEnumByCode(Integer code) {
        for (VideoClipLabel itemEnum : VideoClipLabel.values()) {
            if (ObjectUtil.equals(itemEnum.getCode(), code)) {
                return itemEnum;
            }
        }
        return MAINLAND;
    }

    /**
     * 根据代码获取查询逻辑枚举
     *
     * @param label 标签
     * @return 逻辑枚举
     */
    @JsonCreator
    public static VideoClipLabel getVideoStatusEnumByLabel(String label) {
        for (VideoClipLabel itemEnum : VideoClipLabel.values()) {
            if (itemEnum.getLabel().equals(label)) {
                return itemEnum;
            }
        }
        return MAINLAND;
    }

    /**
     * 根据代码获取标签
     *
     * @param code 代码
     * @return 逻辑枚举
     */
    @JsonCreator
    public static String getLabelByCode(Integer code) {
        for (VideoClipLabel itemEnum : VideoClipLabel.values()) {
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
    public static String getCodeByLabel(String label) {
        for (VideoClipLabel itemEnum : VideoClipLabel.values()) {
            if (itemEnum.getLabel().equals(label)) {
                return itemEnum.getCode();
            }
        }
        return null;
    }
}
