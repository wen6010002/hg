package cn.szhg.oa.domain.enums.jdgz.status;

import cn.hutool.core.util.ObjectUtil;
import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 *监督工作要点-流程状态枚举
 * *
 */
@Getter
@AllArgsConstructor
public enum JdgzydStatusEnums {
    /**
     * 保存
     */
    SAVE("0", "保存,待提交", 0),

    /**
     * 提交（没有用到）
     */
    SUBMIT("1", "提交", 1),


    /**
     * 待纪检监察一科审批
     */
    TODO_APPROVE_JC_YK("2", "待纪检监察一科审批", 2),
    /**
     * 已退回，待修改
     */
    RETURNED("6", "已退回，待修改", 6),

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
        for (JdgzydStatusEnums resultEnums : JdgzydStatusEnums.values()) {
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
        for (JdgzydStatusEnums resultEnums : JdgzydStatusEnums.values()) {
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
        for (JdgzydStatusEnums resultEnums : JdgzydStatusEnums.values()) {
            if (resultEnums.getValue().equals(value)) {
                return resultEnums.label;
            }
        }
        return String.valueOf(value);
    }
}
