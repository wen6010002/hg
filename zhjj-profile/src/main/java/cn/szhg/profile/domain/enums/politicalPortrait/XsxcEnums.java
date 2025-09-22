package cn.szhg.profile.domain.enums.politicalPortrait;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 巡视巡察 枚举类
 *
 * @author jinwuang
 */
@Getter
@AllArgsConstructor
public enum XsxcEnums {
    /**
     * 整改落实
     */
    ZGLS("zgls"),
    /**
     * 监督日志
     */
    JDRZ("jdrz"),
    /**
     * 量化打分
     */
    LHDF("lhdf");

    private final String code;
}
