package cn.szhg.api.oa.response.data.supervise;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * 监督工作统计信息VO
 */
@Data
@Accessors(chain = true)
public class SupervisionStatsVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 政治监督立项 - 项目立项数
     */
    private Integer greatDecisionNum;

    /**
     * 政治监督立项 - 监督报告数
     */
    private Integer greatDecisionRepNum;

    /**
     * 政治监督立项 - 发现问题数
     */
    private Integer greatDecisionIssueNum;

    /**
     * 专项监督立项 - 项目立项数
     */
    private Integer patrolNum;

    /**
     * 专项监督立项 - 监督报告数
     */
    private Integer patrolRepNum;

    /**
     * 专项监督立项 - 发现问题数
     */
    private Integer patrolRepIssueNum;

    /**
     * 整改任务落实数量
     */
    private Integer restNum;

    /**
     * 监督工作日志数量
     */
    private Integer restRepNum;

    /**
     * 量化评估打分数量
     */
    private Integer restRepIssueNum;

    //日常监督//

    /**
     * 监督建议书 (is_zfjdjys = '1')
     */
    private Integer rcjdBook = 0;

    /**
     * 监督建议函 (is_zfjdjys = '3')
     */
    private Integer rcjdLetter = 0;

    /**
     * 监督报告 (is_zfjdjys = '4')
     */
    private Integer rcjdReport = 0;

    /**
     * 主动约谈 (is_zfjdjys = '6')
     */
    private Integer rcjdActiveInterview = 0;

    /**
     * 第一种形态 (is_zfjdjys = '7')
     */
    private Integer rcjdFirstForm = 0;

    /**
     * 其他方式 (is_zfjdjys = '5')
     */
    private Integer rcjdOtherMethods = 0;

    /**
     * 巡查报告
     */
    private Integer inspectionReport = 0;

    /**
     * 审计报告
     */
    private Integer auditReport = 0;

}