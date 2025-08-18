package cn.szhg.profile.politicalPortrait.domain.enums.career;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 行权痕迹查询 枚举类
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
