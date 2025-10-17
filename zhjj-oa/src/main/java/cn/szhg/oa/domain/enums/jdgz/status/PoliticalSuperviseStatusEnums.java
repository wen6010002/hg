package cn.szhg.oa.domain.enums.jdgz.status;

import cn.hutool.core.util.ObjectUtil;
import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum PoliticalSuperviseStatusEnums {
    /**
     * 保存
     */
    SAVE("0", "保存,待提交", 0),

    /**
     * 提交（没有用到）
     */
    SUBMIT("1", "提交", 1),

    /**
     * 待派驻组组长审批
     */
    TODO_APPROVE_GROUP("2", "待派驻组组长审批", 2),

    /**
     * 待纪检监察一科审批
     */
    TODO_APPROVE_JC_YK("3", "待纪检监察一科审批", 3),

    /**
     * 待监察室室领导审批
     */
    TODO_APPROVE_JC_LEADER("4", "待监察室室领导审批", 4),

    /**
     * 已退回
     */
    RETURNED("5", "已退回,待修改", 5),

    /**
     * 待反馈
     */
    TODO_FEEDBACK("6", "待反馈", 6),

    /**
     * 反馈后已退回,待反馈
     */
    FEEDBACK_AND_RETURNED("7", "反馈后已退回,待反馈", 7),

    /**
     * 反馈,待派驻组组长审批
     */
    FEEDBACK_AND_TODO_APPROVE_GROUP("8", "反馈,待派驻组组长审批", 8),

    /**
     * 办结
     */
    FINISH("200", "办结", 200);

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
        for (PoliticalSuperviseStatusEnums resultEnums : PoliticalSuperviseStatusEnums.values()) {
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
        for (PoliticalSuperviseStatusEnums resultEnums : PoliticalSuperviseStatusEnums.values()) {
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
        for (PoliticalSuperviseStatusEnums resultEnums : PoliticalSuperviseStatusEnums.values()) {
            if (resultEnums.getValue().equals(value)) {
                return resultEnums.label;
            }
        }
        return String.valueOf(value);
    }
}
