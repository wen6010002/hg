package cn.szhg.api.customsbusiness.vo.check;

import lombok.Data;

import java.io.Serializable;

/**
 * 散点vo
* */
@Data
public class FreightInspectionVo implements Serializable {
    /** 散点位置 */
    private Double scatterValue;

    /** 散点时间 */
    private String scatterTime;

    /** 散点y轴 */
    private String scatterYaxis;
}
