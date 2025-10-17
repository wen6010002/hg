package cn.szhg.oa.domain.enums.jdgz.type;

import cn.hutool.core.util.ObjectUtil;
import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * JdgzTypeEnums 监督工作类型枚举类
 */
@Getter
@AllArgsConstructor
public enum JdgzTypeEnums {
    /**
     * 监督工作要点
     */
    JDGZYD("jdgz-keyPoint", "监督工作要点"),
    /**
     * 专项监督
     */
    ZXJD("jdgz-zxjd", "专项监督"),
    /**
     * 专项监督办理
     */
    ZXJD_DETAIL("jdgz-zxjd-detail", "专项监督办理"),
    /**
     * 日常监督
     */
    RCJD("jdgz-rcjd", "日常监督"),
    /**
     * 政治监督
     */
    ZZJD("jdgz-zzjd", "政治监督");
    /**
     * 类型代码
     */
    private final String code;
    /**
     * 类型标签
     */
    private final String label;

    /**
     * 根据代码获取查询类型标签*
     *
     * @param code 代码
     * @return 类型标签
     */
    @JsonCreator
    public static String getLabelByCode(String code) {
        if (ObjectUtil.isNull(code)) {
            return code;
        }
        for (JdgzTypeEnums resultEnums : JdgzTypeEnums.values()) {
            if (resultEnums.getCode().equals(code)) {
                return resultEnums.label;
            }
        }
        return code;
    }

    /**
     * 根据标签获取查询类型代码*
     *
     * @param label 代码
     * @return 类型标签
     */
    @JsonCreator
    public static String getCodeByLabel(String label) {
        if (ObjectUtil.isNull(label)) {
            return label;
        }
        for (JdgzTypeEnums resultEnums : JdgzTypeEnums.values()) {
            if (resultEnums.getLabel().equals(label)) {
                return resultEnums.code;
            }
        }
        return label;
    }
}
