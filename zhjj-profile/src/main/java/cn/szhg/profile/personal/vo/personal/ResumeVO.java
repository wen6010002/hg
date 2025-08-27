package cn.szhg.profile.personal.vo.personal;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;

/**
 * 个人履历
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
