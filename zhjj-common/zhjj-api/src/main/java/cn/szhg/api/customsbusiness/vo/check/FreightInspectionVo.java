package cn.szhg.api.customsbusiness.vo.check;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 散点vo
* */
@Data
public class FreightInspectionVo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /** 散点位置 */
    private Double scatterValue;

    /** 散点时间x轴 */
    private String scatterTime;

    /** 散点y轴 */
    private String scatterYaxis;

    /** 人员 */
    private String onlyPerson;

    /** 关键id */
    private String onlyKey;
}
