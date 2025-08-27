package cn.szhg.profile.personal.vo.personal;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;

/**
 * 考核情况VO
 *
 * @author jinwuang
 */
@Data
public class AssessmentVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 考核时间
     */
    private String assessDate;

    /**
     * 考核结果
     */
    private String assessResult;
}
