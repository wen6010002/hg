package cn.szhg.profile.personal.vo.integrity;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * XfProblem
 */
@Data
public class ClueInfoVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 日期
     */
    private String date;

    /**
     * 来源
     */
    private String origin;

    /**
     * 职务
     */
    private String job;

    /**
     * 被反映人工作单位
     */
    private String workUnit;

    /**
     * 主要问题
     */
    private String mainProblem;

    /**
     * 处置时间
     */
    private String handleDate;

    /**
     * 处置方式（一级）
     */
    private String handleTypeL1;
}
