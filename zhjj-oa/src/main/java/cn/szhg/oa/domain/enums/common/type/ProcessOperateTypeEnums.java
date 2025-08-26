package cn.szhg.oa.domain.enums.common.type;

import cn.hutool.core.util.ObjectUtil;
import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * ProcessOperateTypeEnums 流程操作类型
 *
 * @author lichong
 * &#064;createTime  2025/08/21 15:51:23
 *
 */
@Getter
@AllArgsConstructor
public enum ProcessOperateTypeEnums {

    /**
     * 0: 待办 未操作（可撤回）
     */
    NOT_OPERATED("0", "未操作", 0),

    /**
     * 1: 通过|同意
     */
    PASS("1", "审批通过", 1),

    /**
     * 2: 不通过|不同意
     */
    NO_PASS("2", "审批不通过", 2),

    /**
     * 3: 流转至上级审批
     */
    TRANSFERENCE("3", "流转至上级审批", 3),

//    /**
//     * 4: 撤回
//     */
//    WITHDRAW_STATUS("4", "撤回", 4),

    /**
     * 11: 一般操作，如提交，修改，反馈等等
     */
    GENERAL_OPERATE("11", "一般操作，如提交，修改，反馈等等", 11),

    /**
     * 100: 创建（不可撤回）
     */
    CREATE("100", "创建", 100),
    /**
     * 101: 提交 (通常提交)
     */
    COMMON_SUBMIT("101", "提交", 101),
    /**
     * 102: 修改
     */
    MODIFY_SUBMIT("102", "修改保存", 102),
    /**
     * 103: 反馈
     */
    FEEDBACK_SUBMIT("103", "反馈", 103),
    /**
     * 104: 退回
     */
    RETURN_SUBMIT("104", "退回", 104),
    /**
     * 105: 同意
     */
    AGREE("105", "同意", 105),
    /**
     * 106: 不同意
     */
    DISAGREE("106", "不同意", 106),

    /**
     * 200: 办结（不可撤回）
     */
    FINISH_COMPLETION("200", "办结", 200);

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
        for (ProcessOperateTypeEnums resultEnums : ProcessOperateTypeEnums.values()) {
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
        for (ProcessOperateTypeEnums resultEnums : ProcessOperateTypeEnums.values()) {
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
        for (ProcessOperateTypeEnums resultEnums : ProcessOperateTypeEnums.values()) {
            if (resultEnums.getValue().equals(value)) {
                return resultEnums.label;
            }
        }
        return String.valueOf(value);
    }
}
