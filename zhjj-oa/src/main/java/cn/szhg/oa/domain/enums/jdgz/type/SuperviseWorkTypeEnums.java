package cn.szhg.oa.domain.enums.jdgz.type;

import cn.hutool.core.util.ObjectUtil;
import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 监督工作方式枚举类
 */
@Getter
@AllArgsConstructor
public enum SuperviseWorkTypeEnums {

    /**
     * 调阅台账
     */
    CHECK_ACCOUNTS("0", "调阅台账", 0),

    /**
     * 谈话了解
     */
    TALK_UNDERSTANDING("1", "谈话了解", 1),

    /**
     * 现场调研检查
     */
    FIELD_RESEARCH("2", "现场调研检查", 2),

    /**
     * 问卷调查
     */
    QUESTIONNAIRE_SURVEY("3", "问卷调查", 3),

    /**
     * 跟班作业
     */
    FOLLOW_UP_WORK("4", "跟班作业", 4),

    /**
     * 视频监督
     */
    VIDEO_SUPERVISION("5", "视频监督", 5),

    /**
     * 系统数据分析
     */
    SYSTEM_DATA_ANALYSIS("6", "系统数据分析", 6),

    /**
     * 企业接访走访
     */
    ENTERPRISE_VISIT("7", "企业接访走访", 7),

    /**
     * 参加或列席会议
     */
    ATTEND_MEETING("8", "参加或列席会议", 8),

    /**
     * 明察暗访
     */
    SECRET_VISIT("9", "明察暗访", 9),

    /**
     * 随组监督
     */
    FOLLOW_GROUP_SUPERVISION("10", "随组监督", 10),

    /**
     * 其他方式
     */
    OTHER_METHODS("100", "其他方式", 100);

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
        for (SuperviseWorkTypeEnums resultEnums : SuperviseWorkTypeEnums.values()) {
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
        for (SuperviseWorkTypeEnums resultEnums : SuperviseWorkTypeEnums.values()) {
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
        for (SuperviseWorkTypeEnums resultEnums : SuperviseWorkTypeEnums.values()) {
            if (resultEnums.getValue().equals(value)) {
                return resultEnums.label;
            }
        }
        return String.valueOf(value);
    }
}
