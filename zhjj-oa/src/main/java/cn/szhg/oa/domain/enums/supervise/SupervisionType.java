package cn.szhg.oa.domain.enums.supervise;

import lombok.Getter;

/**
 * 日常监督类型枚举
 */
@Getter
public enum SupervisionType {

    BOOK("1", "监督建议书"),
    LETTER("3", "监督建议函"),
    REPORT("4", "监督报告"),
    ACTIVE_INTERVIEW("6", "主动约谈"),
    FIRST_FORM("7", "第一种形态"),
    OTHER_METHODS("5", "其他方式");

    private final String code;
    private final String desc;

    SupervisionType(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}