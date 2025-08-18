package cn.szhg.profile.politicalPortrait.domain.enums.Supervise;

import lombok.Getter;

/**
 * 模块类型
 */
@Getter
public enum ModuleTypeEnums {

    ZZJD_JDBG("zzjd_jdbg"),
    ZZJD_FXWT("zzjd_fxwt"),
    ZXJD_JDBG("zxjd_jdbg"),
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
