package cn.szhg.oa.domain.enums.jdgz.type;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 监督工作标签类型枚举
 * 用于区分不同类型的监督工作标签
 *
 * @author system
 * @since 2025-11-17
 */
@Getter
@AllArgsConstructor
public enum JdgzydLabelType {

    /**
     * 年度计划 modelType为 0
     */
    ANNUAL_PLAN("0", "年度计划"),

    /**
     * 监督要点 modelType为 1
     */
    SUPERVISION_KEY_POINT("1", "监督要点"),

    /**
     * 工作提示 modelType为 2
     */
    WORK_PROMPT("2", "工作提示");

    /**
     * 类型代码
     */
    private final String code;

    /**
     * 类型标签
     */
    private final String label;
}