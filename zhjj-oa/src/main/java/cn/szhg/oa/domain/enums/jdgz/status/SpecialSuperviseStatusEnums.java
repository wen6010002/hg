package cn.szhg.oa.domain.enums.jdgz.status;

import cn.hutool.core.util.ObjectUtil;
import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 专项监督状态枚举
 */
@Getter
@AllArgsConstructor
public enum SpecialSuperviseStatusEnums {

    /**
     * 0: 保存
     */
    SAVE("0", "保存,待提交", 0),

    /**
     * 2: 立项,待派驻组组长审批  【派驻纪检组专项监督】
     */
    TODO_CHECK_GROUP("2", "立项,待派驻组组长审批", 2),

    /**
     * 3: 立项,待纪检监察一科审批  【党委纪检组专项监督】
     */
    TODO_CHECK_JC_YK("3", "立项,待纪检监察一科审批", 3),

    /**
     * 4: 立项,待监察室室领导审批  【党委纪检组专项监督】
     */
    TODO_CHECK_JC_LEADER("4", "立项,待监察室室领导审批", 4),

    /**
     * 5: 立项已退回,待修改后重新提交
     */
    RETURNED("5", "立项已退回,待修改后重新提交", 5),

    /**
     * 6: 待发布
     */
    RELEASED("6", "待发布", 6),
    /**
     * 7: 发布成功,监督主体填报中,待办结
     */
    TODO_SUBJECT_PERSON_FILL("7", "待监督主体填报", 7),

    /**
     * 200: 办结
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
        for (SpecialSuperviseStatusEnums resultEnums : SpecialSuperviseStatusEnums.values()) {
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
        for (SpecialSuperviseStatusEnums resultEnums : SpecialSuperviseStatusEnums.values()) {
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
        for (SpecialSuperviseStatusEnums resultEnums : SpecialSuperviseStatusEnums.values()) {
            if (resultEnums.getValue().equals(value)) {
                return resultEnums.label;
            }
        }
        return String.valueOf(value);
    }
}
