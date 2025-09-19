package cn.szhg.profile.politicalPortrait.domain.enums.Supervise;

import lombok.Getter;

/**
 * 模块类型
 */
@Getter
public enum ModuleTypeEnums {

    /**
     * 政治监督立项（落实重大决策部署监督）-监督报告
     */
    ZZJD_JDBG("zzjd_jdbg"),
    /**
     * 政治监督立项（落实重大决策部署监督）-发现问题
     */
    ZZJD_FXWT("zzjd_fxwt"),
    /**
     * 专项监督立项-监督报告
     */
    ZXJD_JDBG("zxjd_jdbg"),
    /**
     * 专项监督立项-发现问题
     */
    ZXJD_FXWT("zxjd_fxwt"),

    RCJD_JDJYS("rcjd_jdjys"),
    RCJD_JDJYH("rcjd_jdjyh"),
    RCJD_JDBG("rcjd_jdbg"),
    RCJD_ZDYT("rcjd_zdyt"),
    RCJD_DYZXT("rcjd_dyzxt"),
    RCJD_QTFS("rcjd_qtfs");

    private final String code;

    ModuleTypeEnums(String code) {
        this.code = code;
    }
}
