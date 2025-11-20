package cn.szhg.profile.domain.enums.executiveTrace;

import lombok.Getter;

import java.io.Serializable;

/**
 * 关系枚举
 *
 * @author jin
 */
@Getter
public enum RelationEnum implements Serializable {
    PERSON("person","个人"),
    DEPT("dept","部门");
    private final String code;
    private final String name;
    RelationEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }
}
