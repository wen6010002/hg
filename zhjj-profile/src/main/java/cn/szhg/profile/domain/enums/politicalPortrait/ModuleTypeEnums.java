package cn.szhg.profile.domain.enums.politicalPortrait;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 模块类型
 *
 * @author jinwuang
 */
@Getter
@AllArgsConstructor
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

    /**
     * 日常监督-监督建议书
     */
    RCJD_JDJYS("rcjd_jdjys"),
    /**
     * 日常监督-监督建议书
     */
    RCJD_JDJYH("rcjd_jdjyh"),
    /**
     * 日常监督-监督报告
     */
    RCJD_JDBG("rcjd_jdbg"),
    /**
     * 日常监督-主动约谈
     */
    RCJD_ZDYT("rcjd_zdyt"),
    /**
     * 日常监督-第一种形态
     */
    RCJD_DYZXT("rcjd_dyzxt"),
    /**
     * 日常监督-其他方式
     */
    RCJD_QTFS("rcjd_qtfs");

    private final String code;
}
