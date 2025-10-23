package cn.szhg.profile.domain.enums.politicalPortrait;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 文档类型枚举
 * 用于定义政治生态画像中涉及的各类文档类型
 *
 * @author jinwuang
 */
@Getter
@AllArgsConstructor
public enum DocumentTypeEnums {

    /**
     * 工作总结
     * code: work_summary
     * displayName: 工作总结
     */
    WORK_SUMMARY("work_summary", "工作总结"),

    /**
     * 巡查报告
     * code: inspection_report
     * displayName: 巡查报告
     */
    INSPECTION_REPORT("inspection_report", "巡查报告"),

    /**
     * 审计报告
     * code: audit_report
     * displayName: 审计报告
     */
    AUDIT_REPORT("audit_report", "审计报告"),

    /**
     * 民主生活会
     * code: meeting_record
     * displayName: 民主生活会
     */
    DEMOCRASTIC_MEETING("democratic_meeting", "民主生活会"),

    /**
     * 会商会
     * code: training_record
     * displayName: 会商会
     */
    CONSULTATIVE_MEETING("consultative_meeting", "会商会"),

    /**
     * 全面从严治党
     * code: training_report
     * displayName: 全面从严治党
     */
    COMPREHENSIVELY_PARTY("comprehensively_party", "全面从严治党");

    /**
     * 文档类型编码
     */
    private final String code;

    /**
     * 文档类型显示名称
     */
    private final String displayName;
}
