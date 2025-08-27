package cn.szhg.profile.personal.vo.integrity;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class PetitionInfoVO implements Serializable {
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
}
