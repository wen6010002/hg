package cn.szhg.oa.domain.enums.jdgz.type;

import cn.hutool.core.util.ObjectUtil;
import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 政治监督监督成果应用枚举类
 */
@Getter
@AllArgsConstructor
public enum SuperviseApplicationTypeEnums {


    /**
     * 无文件
     */
    NO_FILE("0", "无文件", 0),

    /**
     * 纪律检查建议
     */
    DISCIPLINE_INSPECTION_SUGGESTION("1", "纪律检查建议", 1),

    /**
     * 监督建议
     */
    SUPERVISION_SUGGESTION("3", "监督建议", 3),

    /**
     * 监督报告
     */
    SUPERVISION_REPORT("4", "监督报告", 4),

    /**
     * 主动约谈
     */
    PROACTIVE_INTERVIEW("6", "主动约谈", 6),

    /**
     * 第一种形态
     */
    FIRST_FORM("7", "第一种形态", 7),

    /**
     * 其他方式
     */
    OTHER_METHODS("5", "其他方式", 5);

    /**
     * 类型代码
     */
    private final String code;
    /**
     * 类型标签
     */
    private final String label;
    /**
     * 类型代码值int
     */
    private final Integer value;

    /**
     * 根据代码获取查询类型代码*
     *
     * @param value 代码
     * @return 类型标签
     */
    @JsonCreator
    public static String getCodeByValue(Integer value) {
        if (ObjectUtil.isNull(value)) {
            return String.valueOf(value);
        }
        for (SuperviseApplicationTypeEnums resultEnums : SuperviseApplicationTypeEnums.values()) {
            if (resultEnums.getValue().equals(value)) {
                return resultEnums.code;
            }
        }
        return String.valueOf(value);
    }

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
        for (SuperviseApplicationTypeEnums resultEnums : SuperviseApplicationTypeEnums.values()) {
            if (resultEnums.getCode().equals(code)) {
                return resultEnums.label;
            }
        }
        return code;
    }

    /**
     * 根据代码获取查询类型标签*
     *
     * @param value 代码
     * @return 类型标签
     */
    @JsonCreator
    public static String getLabelByValue(Integer value) {
        if (ObjectUtil.isNull(value)) {
            return String.valueOf(value);
        }
        for (SuperviseApplicationTypeEnums resultEnums : SuperviseApplicationTypeEnums.values()) {
            if (resultEnums.getValue().equals(value)) {
                return resultEnums.label;
            }
        }
        return String.valueOf(value);
    }

}
