package cn.szhg.profile.vo.personal.personal;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;

/**
 * 个人履历视图对象
 * 用于封装个人的工作经历和职务变动信息
 *
 * @author jinwuang
 */
@Data
public class ResumeVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 开始时间
     */
    private String startDate;

    /**
     * 结束时间
     */
    private String endDate;

    /**
     * 工作单位
     */
    private String workUnitInfo;

    /**
     * 职务级别
     */
    private String postLevel;
}
