package cn.szhg.oa.domain.enums.jdgz.type;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 监督工作日志类型枚举类
 */
@Getter
@AllArgsConstructor
public enum SuperviseWorkLogTypeEnums {

    PROBLEM("0", "发现问题", 0),

    SUGGESTION("1", "提出意见", 1);

    /**
     * 类型代码
     */
    private final String code;
    /**
     * 类型标签
     */
    private final String label;
    /**
     * 类型代码值int
     */
    private final Integer value;


}
