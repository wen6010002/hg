package cn.szhg.api.oa.response.data;

import lombok.Data;

import java.io.Serializable;

/**
 * 廉政统计信息响应对象
 * @author system
 * @since 2025-08-20
 */
@Data
public class IntegrityStatistics implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 问题线索数量
     */
    private Integer problemCluesCount;

    /**
     * 党纪处分数量
     */
    private Integer partyDisciplinesCount;

    /**
     * 政务处分数量
     */
    private Integer administrativeDisciplinesCount;

    /**
     * 总数量
     */
    private Integer totalCount;

    public IntegrityStatistics() {
        this.problemCluesCount = 0;
        this.partyDisciplinesCount = 0;
        this.administrativeDisciplinesCount = 0;
        this.totalCount = 0;
    }

    public IntegrityStatistics(Integer problemCluesCount, Integer partyDisciplinesCount, Integer administrativeDisciplinesCount) {
        this.problemCluesCount = problemCluesCount == null ? 0 : problemCluesCount;
        this.partyDisciplinesCount = partyDisciplinesCount == null ? 0 : partyDisciplinesCount;
        this.administrativeDisciplinesCount = administrativeDisciplinesCount == null ? 0 : administrativeDisciplinesCount;
        this.totalCount = this.problemCluesCount + this.partyDisciplinesCount + this.administrativeDisciplinesCount;
    }
}