package cn.szhg.oa.domain.enums.xczg;

import cn.hutool.core.util.ObjectUtil;
import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 巡察整改-整改任务落实-反馈会议状态枚举
 * @since 2025-09-18
 */
@Getter
@AllArgsConstructor
public enum FeedBackMeetingFlagEnums {

    /**
     * 1：保存,待提交
     */
    SAVE("1", "保存,待提交", 1),

    /**
     * :2：待科长审批
     */
    TODO_APPROVE_GROUP("2", "待科长审批", 2),

    /**
     * 3:审批未通过，待修改
     */
    TODO_MODIFY("3", "审批未通过，待修改", 3),

    /**
     * 已完成
     */
    FINISH("200", "已完成", 200);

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
        for (FeedBackMeetingFlagEnums resultEnums : FeedBackMeetingFlagEnums.values()) {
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
        for (FeedBackMeetingFlagEnums resultEnums : FeedBackMeetingFlagEnums.values()) {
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
        for (FeedBackMeetingFlagEnums resultEnums : FeedBackMeetingFlagEnums.values()) {
            if (resultEnums.getValue().equals(value)) {
                return resultEnums.label;
            }
        }
        return String.valueOf(value);
    }
}
