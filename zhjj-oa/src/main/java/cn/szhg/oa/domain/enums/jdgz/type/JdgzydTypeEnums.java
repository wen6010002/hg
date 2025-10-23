package cn.szhg.oa.domain.enums.jdgz.type;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 *  监督工作类型枚举
 */
@Getter
@AllArgsConstructor
public enum JdgzydTypeEnums {
    /**
     * 一级标签
     */
    FIRST("0","一级标签"),

    /**
     * 二级标签
     */
    SECOND("1" ,"二级标签");

    private final String code;
    private final String description;


}
