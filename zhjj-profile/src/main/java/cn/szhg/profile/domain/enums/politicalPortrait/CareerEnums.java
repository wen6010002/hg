package cn.szhg.profile.domain.enums.politicalPortrait;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 行权痕迹查询枚举类
 *
 * @author jinwuang
 */
@Getter
@AllArgsConstructor
public enum CareerEnums {

    RESULT("RESULT"),

    ROLE("ROLE"),

    ASSIGN_DEPT_NAME("ASSIGN_DEPT_NAME"),

    CUSTOMS_CODE("CUSTOMS_CODE");

    private final String value;

}
