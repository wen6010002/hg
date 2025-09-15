package cn.szhg.profile.politicalPortrait.domain.enums.Supervise;

import lombok.Getter;

/**
 * ModuleName
 */
@Getter
public enum ModuleName {
    ZZJD_JDBG("zzjd_jdbg", "政治监督立项-监督报告"),
    ZZJD_FXWT("zzjd_fxwt", "政治监督立项-发现问题"),
    ZXJD_JDBG("zxjd_jdbg", "专项监督立项-监督报告"),
    ZXJD_FXWT("zxjd_fxwt", "专项监督立项-发现问题");

    private final String code;
    private final String desc;

    ModuleName(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

}