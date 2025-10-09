package cn.szhg.profile.domain.enums.politicalPortrait.executive;

import lombok.Getter;

import java.io.Serializable;

/**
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
