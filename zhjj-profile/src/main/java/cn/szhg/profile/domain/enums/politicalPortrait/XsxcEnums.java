package cn.szhg.profile.domain.enums.politicalPortrait;

import lombok.Getter;

/**
 * 巡视巡察 枚举类
 */
@Getter
public enum XsxcEnums {

    ZGLS("zgls"),
    JDRZ("jdrz"),
    LHDF("lhdf");

    private final String code;

    XsxcEnums(String code) {
        this.code = code;
    }
}
