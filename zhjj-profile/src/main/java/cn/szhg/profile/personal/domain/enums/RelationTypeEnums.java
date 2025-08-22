package cn.szhg.profile.personal.domain.enums;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RelationTypeEnums {
    CLASSMATE("同学"),
    COLLEAGUE("同事"),
    RELATIVE("亲属"),
    FELLOWTOWNSMAN("同乡"),
    SAME_MANNER("同期入职海关");

    /**
     * 描述
     */
    private final String relation;

}