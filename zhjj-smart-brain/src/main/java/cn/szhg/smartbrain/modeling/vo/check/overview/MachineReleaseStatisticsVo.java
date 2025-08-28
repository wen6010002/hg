package cn.szhg.smartbrain.modeling.vo.check.overview;


import lombok.Data;


import java.io.Serializable;

/**
 * 机检连续直放查验审批信息统计
 * */
@Data
public class MachineReleaseStatisticsVo implements Serializable {

    /** 审批科长 */
    private String chief;

    /** 审像次数 */
    private Integer checkCount;

    /** 直放次数 */
    private Integer directCount;

    /** 转人工次数 */
    private Integer convertCount;

    /** 直放占比 */
    private Double directRate;

}

