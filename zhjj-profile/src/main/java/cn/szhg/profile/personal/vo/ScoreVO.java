package cn.szhg.profile.personal.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * 中间得分
 */
@Data
@AllArgsConstructor
public class ScoreVO {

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
