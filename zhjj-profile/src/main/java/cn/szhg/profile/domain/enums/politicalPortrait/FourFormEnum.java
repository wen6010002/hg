package cn.szhg.profile.domain.enums.politicalPortrait;

import lombok.Getter;

/**
 * 监督执纪“四种形态”枚举
 *
 * @author jin
 */
@Getter
public enum FourFormEnum {

    FIRST("1", "第一种形态：经常开展批评和自我批评、约谈函询"),
    SECOND("2", "第二种形态：党纪轻处分、组织调整"),
    THIRD("3", "第三种形态：党纪重处分、重大职务调整"),
    FOURTH("4", "第四种形态：严重违纪涉嫌违法立案审查");

    private final String code;
    private final String description;

    FourFormEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }
}