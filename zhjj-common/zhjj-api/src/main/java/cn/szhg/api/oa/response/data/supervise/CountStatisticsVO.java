package cn.szhg.api.oa.response.data.supervise;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 统计数量结果VO
 */
@Data
public class CountStatisticsVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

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
}