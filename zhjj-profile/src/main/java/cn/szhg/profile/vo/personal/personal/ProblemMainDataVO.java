package cn.szhg.profile.vo.personal.personal;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;

/**
 * 问题线索摘要
 *
 * @author jinwuang
 */
@Data
public class ProblemMainDataVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 问题类型
     */
    private String problemType;

    /**
     * 问题时间
     */
    private String problemDate;

    /**
     * 问题详情
     */
    private String problemDetail;

}