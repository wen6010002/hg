package cn.szhg.profile.vo.executiveTrace;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 行权痕迹个人履历实体类
 * 用于封装个人职业履历的时间段和工作单位信息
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
}
