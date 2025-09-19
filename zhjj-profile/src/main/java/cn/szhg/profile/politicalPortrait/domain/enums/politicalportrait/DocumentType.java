package cn.szhg.profile.politicalPortrait.domain.enums.politicalportrait;

import lombok.Getter;

/**
 * 文档类型枚举
 */

@Getter
public enum DocumentType {

    WORK_SUMMARY("work_summary", "工作总结"),
    INSPECTION_REPORT("inspection_report", "巡查报告"),
    AUDIT_REPORT("audit_report", "审计报告");

    private final String code;
    private final String displayName;

    DocumentType(String code, String displayName) {
        this.code = code;
        this.displayName = displayName;
    }
}