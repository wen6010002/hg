package cn.szhg.profile.vo.personal.personal;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 评分信息视图对象
 * 用于展示各类评分指标的综合得分情况
 *
 * @author jinwuang
 */
@Data
@AllArgsConstructor
public class ScoreVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 报告责任类
     */
    private Integer reportScore;

    /**
     * 内控预警类
     */
    private Integer warningScore;

    /**
     * 行权异动类
     */
    private Integer exerciseScore;

    /**
     * 案件特征类
     */
    private Integer caseScore;

    /**
     * 外部环境类
     */
    private Integer environmentScore;

    /**
     * 人事管理类
     */
    private Integer personnelScore;
}
