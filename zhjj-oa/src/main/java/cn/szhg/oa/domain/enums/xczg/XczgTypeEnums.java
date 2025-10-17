package cn.szhg.oa.domain.enums.xczg;

import cn.hutool.core.util.ObjectUtil;
import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * XczgTypeEnums 巡察整改类型枚举类
 */
@Getter
@AllArgsConstructor
public enum XczgTypeEnums {
    /**
     * 反馈会议
     */
    FEEDBACK_MEETING("xsxc_feedback_meeting", "反馈会议"),
    /**
     * 整改方案
     */
    RECTIFICATION("xsxc-rectification", "整改方案"),
    /**
     * 中长期整改
     */
    PERMANENTLY("xsxc-permanently","中长期整改"),
    /**
     * 民主生活会材料
     */
    DEMOCRATIC_LIFE("xsxc-democraticLife", "民主生活会材料"),
    /**
     * 集中整改报告
     */
    CENTRALIZED_PROCESS("xsxc-centralizedProgress", "集中整改报告"),
    /**
     * 整改落实反馈
     */
    SUPERVISE_CHILD("xsxc-superviseChild", "整改落实反馈"),
    /**
     * 整改检查记录
     */
    SUPERVISE_LOG("xsxc-superviseLog", "整改检查记录");
    /**
     * 类型代码
     */
    private final String code;
    /**
     * 类型标签
     */
    private final String label;

    /**
     * 根据代码获取查询类型标签*
     *
     * @param code 代码
     * @return 类型标签
     */
    @JsonCreator
    public static String getLabelByCode(String code) {
        if (ObjectUtil.isNull(code)) {
            return code;
        }
        for (XczgTypeEnums resultEnums : XczgTypeEnums.values()) {
            if (resultEnums.getCode().equals(code)) {
                return resultEnums.label;
            }
        }
        return code;
    }

    /**
     * 根据标签获取查询类型代码*
     *
     * @param label 代码
     * @return 类型标签
     */
    @JsonCreator
    public static String getCodeByLabel(String label) {
        if (ObjectUtil.isNull(label)) {
            return label;
        }
        for (XczgTypeEnums resultEnums : XczgTypeEnums.values()) {
            if (resultEnums.getLabel().equals(label)) {
                return resultEnums.code;
            }
        }
        return label;
    }


    /**
     * 桶名常量
     */
    public static final String BUCKET_NAME = "xczg";
}

