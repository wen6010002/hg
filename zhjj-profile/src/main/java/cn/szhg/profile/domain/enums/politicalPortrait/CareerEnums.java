package cn.szhg.profile.domain.enums.politicalPortrait;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 行权痕迹查询枚举类
 * 用于定义行权痕迹查询中涉及的字段类型枚举值
 *
 * @author jinwuang
 */
@Getter
@AllArgsConstructor
public enum CareerEnums {

    /**
     * 结果字段枚举值
     * 对应数据库中的RESULT字段
     */
    RESULT("RESULT"),

    /**
     * 角色字段枚举值
     * 对应数据库中的ROLE字段
     */
    ROLE("ROLE"),

    /**
     * 指定部门名称字段枚举值
     * 对应数据库中的ASSIGN_DEPT_NAME字段
     */
    ASSIGN_DEPT_NAME("ASSIGN_DEPT_NAME"),

    /**
     * 海关代码字段枚举值
     * 对应数据库中的CUSTOMS_CODE字段
     */
    CUSTOMS_CODE("CUSTOMS_CODE");

    /**
     * 枚举值对应的字段名
     */
    private final String value;

}
