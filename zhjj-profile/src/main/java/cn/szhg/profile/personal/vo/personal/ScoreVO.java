package cn.szhg.profile.personal.vo.personal;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 中间得分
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
