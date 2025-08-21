package cn.szhg.oa.domain.constant.dflj.type;

import lombok.Getter;

/**
 * 信访问题类型枚举
 * @author system
 * @since 2025-08-20
 */
@Getter
public enum XfProblemTypeEnum {

    /**
     * 信访举报
     */
    PETITION_REPORT("信访举报", "信访举报"),

    /**
     * 问题线索
     */
    PROBLEM_CLUE("问题线索", "问题线索"),

    /**
     * 初步核实
     */
    PRELIMINARY_VERIFICATION("初步核实", "初步核实");

    /**
     * 枚举编码
     */
    private final String code;

    /**
     * 枚举描述
     */
    private final String desc;

    XfProblemTypeEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    /**
     * 根据编码获取枚举
     *
     * @param code 编码
     * @return 枚举对象
     */
    public static XfProblemTypeEnum getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (XfProblemTypeEnum typeEnum : values()) {
            if (typeEnum.getCode().equals(code)) {
                return typeEnum;
            }
        }
        return null;
    }

    /**
     * 根据编码获取描述
     *
     * @param code 编码
     * @return 描述
     */
    public static String getDescByCode(String code) {
        XfProblemTypeEnum typeEnum = getByCode(code);
        return typeEnum != null ? typeEnum.getDesc() : "";
    }

    /**
     * 判断编码是否有效
     *
     * @param code 编码
     * @return 是否有效
     */
    public static boolean isValidCode(String code) {
        return getByCode(code) != null;
    }
}
