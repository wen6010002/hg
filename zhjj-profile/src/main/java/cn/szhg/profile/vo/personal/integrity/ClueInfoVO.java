package cn.szhg.profile.vo.personal.integrity;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * 线索信息视图对象
 * 用于封装纪检监察线索的详细信息和处置情况
 *
 * @author jinwuang
 */
@Data
@Accessors(chain = true)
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
