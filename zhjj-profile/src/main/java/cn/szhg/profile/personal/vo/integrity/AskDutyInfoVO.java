package cn.szhg.profile.personal.vo.integrity;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author jinwuang
 */
@Data
public class AskDutyInfoVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 问责对象
     */
    private String askPerson;

    /**
     * 时任职务职级
     */
    private String currentWork;

    /**
     * 实施问责单位
     */
    private String askUnit;

    /**
     * 问责方式
     */
    private String askType;

    /**
     * 作出问责决定时间
     */
    private String askDecideDate;

    /**
     * 文号
     */
    private String number;

    /**
     * 问责事实
     */
    private String askReason;
}
