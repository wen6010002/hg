package cn.szhg.profile.vo.personal.integrity;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 信访情况视图对象
 * 用于封装信访举报相关信息
 *
 * @author jinwuang
 */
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
